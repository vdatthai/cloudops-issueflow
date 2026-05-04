package com.vdatthai.cloudopsissueflow.service;

import com.vdatthai.cloudopsissueflow.entity.Issue;
import com.vdatthai.cloudopsissueflow.entity.IssueSeverity;
import com.vdatthai.cloudopsissueflow.entity.IssueStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class SlaService {

    public LocalDateTime calculateDueDate(IssueSeverity severity, LocalDateTime createdAt) {
        if (severity == null) {
            throw new IllegalArgumentException("Issue severity cannot be null");
        }

        if (createdAt == null) {
            throw new IllegalArgumentException("Created date cannot be null");
        }

        return switch (severity) {
            case CRITICAL -> createdAt.plusHours(4);
            case HIGH -> createdAt.plusHours(12);
            case MEDIUM -> createdAt.plusHours(48);
            case LOW -> createdAt.plusDays(5);
        };
    }

    public boolean isOverdue(Issue issue) {
        return issue.getDueAt() != null
                && LocalDateTime.now().isAfter(issue.getDueAt())
                && issue.getStatus() != IssueStatus.RESOLVED
                && issue.getStatus() != IssueStatus.CLOSED;
    }
}