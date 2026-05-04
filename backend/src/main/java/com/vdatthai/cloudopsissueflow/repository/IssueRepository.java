package com.vdatthai.cloudopsissueflow.repository;

import com.vdatthai.cloudopsissueflow.entity.Issue;
import com.vdatthai.cloudopsissueflow.entity.IssuePriority;
import com.vdatthai.cloudopsissueflow.entity.IssueSeverity;
import com.vdatthai.cloudopsissueflow.entity.IssueStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface IssueRepository extends JpaRepository<Issue, Long> {

    Page<Issue> findByStatusAndPriorityAndSeverity(
            IssueStatus status,
            IssuePriority priority,
            IssueSeverity severity,
            Pageable pageable
    );

    Page<Issue> findByStatus(IssueStatus status, Pageable pageable);

    Page<Issue> findByPriority(IssuePriority priority, Pageable pageable);

    Page<Issue> findBySeverity(IssueSeverity severity, Pageable pageable);

    List<Issue> findByDueAtBeforeAndStatusNotIn(LocalDateTime now, List<IssueStatus> statuses);

    List<Issue> findByStatusNotIn(List<IssueStatus> statuses);

    long countByStatus(IssueStatus status);

    long countByDueAtBeforeAndStatusNot(LocalDateTime now, IssueStatus status);
}