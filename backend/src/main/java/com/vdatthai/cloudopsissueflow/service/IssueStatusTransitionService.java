package com.vdatthai.cloudopsissueflow.service;

import com.vdatthai.cloudopsissueflow.entity.IssueStatus;
import com.vdatthai.cloudopsissueflow.exception.InvalidIssueTransitionException;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Set;

@Service
public class IssueStatusTransitionService {

    private static final Map<IssueStatus, Set<IssueStatus>> VALID_TRANSITIONS = Map.of(
            IssueStatus.OPEN, Set.of(IssueStatus.TRIAGED, IssueStatus.IN_PROGRESS),
            IssueStatus.TRIAGED, Set.of(IssueStatus.IN_PROGRESS, IssueStatus.BLOCKED),
            IssueStatus.IN_PROGRESS, Set.of(IssueStatus.BLOCKED, IssueStatus.RESOLVED),
            IssueStatus.BLOCKED, Set.of(IssueStatus.IN_PROGRESS),
            IssueStatus.RESOLVED, Set.of(IssueStatus.CLOSED, IssueStatus.REOPENED),
            IssueStatus.CLOSED, Set.of(IssueStatus.REOPENED),
            IssueStatus.REOPENED, Set.of(IssueStatus.IN_PROGRESS, IssueStatus.RESOLVED)
    );

    public void validateTransition(IssueStatus currentStatus, IssueStatus nextStatus) {
        if (currentStatus == null || nextStatus == null) {
            throw new InvalidIssueTransitionException("Issue status cannot be null");
        }

        if (currentStatus == nextStatus) {
            return;
        }

        Set<IssueStatus> allowedStatuses = VALID_TRANSITIONS.getOrDefault(currentStatus, Set.of());

        if (!allowedStatuses.contains(nextStatus)) {
            throw new InvalidIssueTransitionException(
                    "Cannot transition issue from " + currentStatus + " to " + nextStatus
            );
        }
    }
}