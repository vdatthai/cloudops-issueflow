package com.vdatthai.cloudopsissueflow.dto;

public class AddCommentRequest {

    private Long authorId;
    private String content;

    public Long getAuthorId() {
        return authorId;
    }

    public String getContent() {
        return content;
    }
}