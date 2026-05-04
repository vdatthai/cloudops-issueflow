package com.vdatthai.cloudopsissueflow.repository;

import com.vdatthai.cloudopsissueflow.entity.Comment;
import com.vdatthai.cloudopsissueflow.entity.Issue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByIssueOrderByCreatedAtAsc(Issue issue);
}