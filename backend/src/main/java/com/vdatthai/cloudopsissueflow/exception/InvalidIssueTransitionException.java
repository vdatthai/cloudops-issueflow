package com.vdatthai.cloudopsissueflow.exception;

public class InvalidIssueTransitionException extends RuntimeException {

    public InvalidIssueTransitionException(String message) {
        super(message);
    }
}