package com.vdatthai.cloudopsissueflow.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "comments")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Issue issue;

    @ManyToOne
    private AppUser author;

    @Column(length = 2000)
    private String content;

    private LocalDateTime createdAt;

    public Long getId() {
        return id;
    }

    public Issue getIssue() {
        return issue;
    }


    public void setIssue(Issue issue) {
        this.issue = issue;
    }


    public AppUser getAuthor() {
        return author;
    }


    public void setAuthor(AppUser author) {
        this.author = author;
    }


    public String getContent() {
        return content;
    }


    public void setContent(String content) {
        this.content = content;
    }


    public LocalDateTime getCreatedAt() {
        return createdAt;
    }


    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}