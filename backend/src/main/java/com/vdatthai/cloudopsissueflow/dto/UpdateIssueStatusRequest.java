package com.vdatthai.cloudopsissueflow.dto;

import com.vdatthai.cloudopsissueflow.entity.IssueStatus;

public class UpdateIssueStatusRequest {

    private IssueStatus status;

    public IssueStatus getStatus() {
        return status;
    }
}