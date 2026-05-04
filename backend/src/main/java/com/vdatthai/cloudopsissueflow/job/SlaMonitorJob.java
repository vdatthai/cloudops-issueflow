package com.vdatthai.cloudopsissueflow.job;

import com.vdatthai.cloudopsissueflow.entity.Issue;
import com.vdatthai.cloudopsissueflow.entity.IssueStatus;
import com.vdatthai.cloudopsissueflow.repository.IssueRepository;
import com.vdatthai.cloudopsissueflow.service.SlaService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SlaMonitorJob {

    private final IssueRepository issueRepository;
    private final SlaService slaService;

    public SlaMonitorJob(IssueRepository issueRepository, SlaService slaService) {
        this.issueRepository = issueRepository;
        this.slaService = slaService;
    }

    @Scheduled(fixedRate = 300000)
    public void updateOverdueIssues() {
        List<Issue> activeIssues = issueRepository.findByStatusNotIn(
                List.of(IssueStatus.RESOLVED, IssueStatus.CLOSED)
        );

        for (Issue issue : activeIssues) {
            issue.setOverdue(slaService.isOverdue(issue));
        }

        issueRepository.saveAll(activeIssues);
    }
}