package com.vdatthai.cloudopsissueflow.controller;

import com.vdatthai.cloudopsissueflow.dto.DashboardSummaryResponse;
import com.vdatthai.cloudopsissueflow.entity.IssueStatus;
import com.vdatthai.cloudopsissueflow.repository.IssueRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
public class DashboardController {

    private final IssueRepository issueRepository;

    public DashboardController(IssueRepository issueRepository) {
        this.issueRepository = issueRepository;
    }

    @GetMapping("/api/dashboard/summary")
    public DashboardSummaryResponse getDashboardSummary() {
        long totalIssues = issueRepository.count();
        long openIssues = issueRepository.countByStatus(IssueStatus.OPEN);
        long inProgressIssues = issueRepository.countByStatus(IssueStatus.IN_PROGRESS);
        long resolvedIssues = issueRepository.countByStatus(IssueStatus.RESOLVED);
        long overdueIssues = issueRepository.countByDueAtBeforeAndStatusNot(
                LocalDateTime.now(),
                IssueStatus.CLOSED
        );

        return new DashboardSummaryResponse(
                totalIssues,
                openIssues,
                inProgressIssues,
                resolvedIssues,
                overdueIssues
        );
    }
}