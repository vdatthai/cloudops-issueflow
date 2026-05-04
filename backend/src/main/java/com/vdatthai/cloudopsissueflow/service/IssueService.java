package com.vdatthai.cloudopsissueflow.service;

import com.vdatthai.cloudopsissueflow.dto.AddCommentRequest;
import com.vdatthai.cloudopsissueflow.dto.AssignIssueRequest;
import com.vdatthai.cloudopsissueflow.dto.CreateIssueRequest;
import com.vdatthai.cloudopsissueflow.dto.UpdateIssueStatusRequest;
import com.vdatthai.cloudopsissueflow.entity.*;
import com.vdatthai.cloudopsissueflow.repository.AppUserRepository;
import com.vdatthai.cloudopsissueflow.repository.CommentRepository;
import com.vdatthai.cloudopsissueflow.repository.IssueAuditLogRepository;
import com.vdatthai.cloudopsissueflow.repository.IssueRepository;
import com.vdatthai.cloudopsissueflow.repository.TeamRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class IssueService {

    private final IssueRepository issueRepository;
    private final AppUserRepository appUserRepository;
    private final TeamRepository teamRepository;
    private final CommentRepository commentRepository;
    private final IssueAuditLogRepository auditLogRepository;
    private final SlaService slaService;
    private final IssueStatusTransitionService issueStatusTransitionService;

    public IssueService(
            IssueRepository issueRepository,
            AppUserRepository appUserRepository,
            TeamRepository teamRepository,
            CommentRepository commentRepository,
            IssueAuditLogRepository auditLogRepository,
            SlaService slaService,
            IssueStatusTransitionService issueStatusTransitionService
    ) {
        this.issueRepository = issueRepository;
        this.appUserRepository = appUserRepository;
        this.teamRepository = teamRepository;
        this.commentRepository = commentRepository;
        this.auditLogRepository = auditLogRepository;
        this.slaService = slaService;
        this.issueStatusTransitionService = issueStatusTransitionService;
    }

    public Issue createIssue(CreateIssueRequest request) {
        AppUser reporter = appUserRepository.findById(request.getReporterId())
                .orElseThrow(() -> new RuntimeException("Reporter not found"));

        Team team = teamRepository.findById(request.getTeamId())
                .orElseThrow(() -> new RuntimeException("Team not found"));

        LocalDateTime now = LocalDateTime.now();

        Issue issue = new Issue();
        issue.setTitle(request.getTitle());
        issue.setDescription(request.getDescription());
        issue.setPriority(request.getPriority());
        issue.setSeverity(request.getSeverity());
        issue.setStatus(IssueStatus.OPEN);
        issue.setReporter(reporter);
        issue.setTeam(team);
        issue.setCreatedAt(now);
        issue.setUpdatedAt(now);

        // SLA due date is now calculated automatically based on severity.
        issue.setDueAt(slaService.calculateDueDate(request.getSeverity(), now));

        issue.setOverdue(false);

        Issue savedIssue = issueRepository.save(issue);

        createAuditLog(savedIssue, "Issue created with status OPEN");

        return savedIssue;
    }

    public Page<Issue> getIssues(
            IssueStatus status,
            IssuePriority priority,
            IssueSeverity severity,
            Pageable pageable
    ) {
        if (status != null && priority != null && severity != null) {
            return issueRepository.findByStatusAndPriorityAndSeverity(status, priority, severity, pageable);
        }

        if (status != null) {
            return issueRepository.findByStatus(status, pageable);
        }

        if (priority != null) {
            return issueRepository.findByPriority(priority, pageable);
        }

        if (severity != null) {
            return issueRepository.findBySeverity(severity, pageable);
        }

        return issueRepository.findAll(pageable);
    }

    public Issue getIssueById(Long id) {
        return issueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Issue not found"));
    }

    public Issue assignIssue(Long issueId, AssignIssueRequest request) {
        Issue issue = getIssueById(issueId);

        AppUser assignee = appUserRepository.findById(request.getAssigneeId())
                .orElseThrow(() -> new RuntimeException("Assignee not found"));

        issue.setAssignee(assignee);
        issue.setUpdatedAt(LocalDateTime.now());

        Issue savedIssue = issueRepository.save(issue);

        createAuditLog(savedIssue, "Issue assigned to user ID " + assignee.getId());

        return savedIssue;
    }

    public Issue updateStatus(Long issueId, UpdateIssueStatusRequest request) {
        Issue issue = getIssueById(issueId);

        IssueStatus oldStatus = issue.getStatus();
        IssueStatus newStatus = request.getStatus();

        // This prevents invalid status changes like OPEN -> CLOSED.
        issueStatusTransitionService.validateTransition(oldStatus, newStatus);

        issue.setStatus(newStatus);
        issue.setUpdatedAt(LocalDateTime.now());

        // Recalculate overdue after the status changes.
        // For example, RESOLVED and CLOSED should not be considered overdue.
        issue.setOverdue(slaService.isOverdue(issue));

        Issue savedIssue = issueRepository.save(issue);

        createAuditLog(savedIssue, "Status changed from " + oldStatus + " to " + newStatus);

        return savedIssue;
    }

    public Comment addComment(Long issueId, AddCommentRequest request) {
        Issue issue = getIssueById(issueId);

        AppUser author = appUserRepository.findById(request.getAuthorId())
                .orElseThrow(() -> new RuntimeException("Author not found"));

        Comment comment = new Comment();
        comment.setIssue(issue);
        comment.setAuthor(author);
        comment.setContent(request.getContent());
        comment.setCreatedAt(LocalDateTime.now());

        Comment savedComment = commentRepository.save(comment);

        createAuditLog(issue, "Comment added by user ID " + author.getId());

        return savedComment;
    }

    public List<IssueAuditLog> getAuditLog(Long issueId) {
        Issue issue = getIssueById(issueId);
        return auditLogRepository.findByIssueOrderByCreatedAtDesc(issue);
    }

    public List<Issue> getOverdueIssues() {
        return issueRepository.findByDueAtBeforeAndStatusNotIn(
                LocalDateTime.now(),
                List.of(IssueStatus.RESOLVED, IssueStatus.CLOSED)
        );
    }

    private void createAuditLog(Issue issue, String action) {
        IssueAuditLog auditLog = new IssueAuditLog();
        auditLog.setIssue(issue);
        auditLog.setAction(action);
        auditLog.setCreatedAt(LocalDateTime.now());

        auditLogRepository.save(auditLog);
    }
}