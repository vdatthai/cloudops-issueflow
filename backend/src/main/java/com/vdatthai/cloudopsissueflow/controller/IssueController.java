package com.vdatthai.cloudopsissueflow.controller;

import com.vdatthai.cloudopsissueflow.dto.AddCommentRequest;
import com.vdatthai.cloudopsissueflow.dto.AssignIssueRequest;
import com.vdatthai.cloudopsissueflow.dto.CreateIssueRequest;
import com.vdatthai.cloudopsissueflow.dto.UpdateIssueStatusRequest;
import com.vdatthai.cloudopsissueflow.entity.Comment;
import com.vdatthai.cloudopsissueflow.entity.Issue;
import com.vdatthai.cloudopsissueflow.entity.IssueAuditLog;
import com.vdatthai.cloudopsissueflow.entity.IssuePriority;
import com.vdatthai.cloudopsissueflow.entity.IssueSeverity;
import com.vdatthai.cloudopsissueflow.entity.IssueStatus;
import com.vdatthai.cloudopsissueflow.service.IssueService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/issues")
public class IssueController {

    private final IssueService issueService;

    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    @PostMapping
    public Issue createIssue(@RequestBody CreateIssueRequest request) {
        return issueService.createIssue(request);
    }

    @GetMapping
    public Page<Issue> getIssues(
            @RequestParam(required = false) IssueStatus status,
            @RequestParam(required = false) IssuePriority priority,
            @RequestParam(required = false) IssueSeverity severity,
            Pageable pageable
    ) {
        return issueService.getIssues(status, priority, severity, pageable);
    }

    @GetMapping("/{id}")
    public Issue getIssueById(@PathVariable Long id) {
        return issueService.getIssueById(id);
    }

    @PatchMapping("/{id}/assign")
    public Issue assignIssue(
            @PathVariable Long id,
            @RequestBody AssignIssueRequest request
    ) {
        return issueService.assignIssue(id, request);
    }

    @PatchMapping("/{id}/status")
    public Issue updateStatus(
            @PathVariable Long id,
            @RequestBody UpdateIssueStatusRequest request
    ) {
        return issueService.updateStatus(id, request);
    }

    @PostMapping("/{id}/comments")
    public Comment addComment(
            @PathVariable Long id,
            @RequestBody AddCommentRequest request
    ) {
        return issueService.addComment(id, request);
    }

    @GetMapping("/{id}/audit-log")
    public List<IssueAuditLog> getAuditLog(@PathVariable Long id) {
        return issueService.getAuditLog(id);
    }

    @GetMapping("/overdue")
    public List<Issue> getOverdueIssues() {
        return issueService.getOverdueIssues();
    }
}