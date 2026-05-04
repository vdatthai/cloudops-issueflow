package com.vdatthai.cloudopsissueflow.dto;

public class DashboardSummaryResponse {

    private long totalIssues;
    private long openIssues;
    private long inProgressIssues;
    private long resolvedIssues;
    private long overdueIssues;

    public DashboardSummaryResponse(
            long totalIssues,
            long openIssues,
            long inProgressIssues,
            long resolvedIssues,
            long overdueIssues
    ) {
        this.totalIssues = totalIssues;
        this.openIssues = openIssues;
        this.inProgressIssues = inProgressIssues;
        this.resolvedIssues = resolvedIssues;
        this.overdueIssues = overdueIssues;
    }

    public long getTotalIssues() {
        return totalIssues;
    }

    public long getOpenIssues() {
        return openIssues;
    }

    public long getInProgressIssues() {
        return inProgressIssues;
    }

    public long getResolvedIssues() {
        return resolvedIssues;
    }

    public long getOverdueIssues() {
        return overdueIssues;
    }
}