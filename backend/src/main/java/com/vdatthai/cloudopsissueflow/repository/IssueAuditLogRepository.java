package com.vdatthai.cloudopsissueflow.repository;

import com.vdatthai.cloudopsissueflow.entity.Issue;
import com.vdatthai.cloudopsissueflow.entity.IssueAuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IssueAuditLogRepository extends JpaRepository<IssueAuditLog, Long> {

    List<IssueAuditLog> findByIssueOrderByCreatedAtDesc(Issue issue);
}