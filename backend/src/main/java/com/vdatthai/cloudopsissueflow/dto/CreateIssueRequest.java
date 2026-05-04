package com.vdatthai.cloudopsissueflow.dto;

import com.vdatthai.cloudopsissueflow.entity.IssuePriority;
import com.vdatthai.cloudopsissueflow.entity.IssueSeverity;

import java.time.LocalDateTime;

public class CreateIssueRequest {

    private String title;
    private String description;
    private IssuePriority priority;
    private IssueSeverity severity;
    private Long reporterId;
    private Long teamId;
    private LocalDateTime dueAt;

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public IssuePriority getPriority() {
        return priority;
    }

    public IssueSeverity getSeverity() {
        return severity;
    }

    public Long getReporterId() {
        return reporterId;
    }

    public Long getTeamId() {
        return teamId;
    }

    public LocalDateTime getDueAt() {
        return dueAt;
    }
}