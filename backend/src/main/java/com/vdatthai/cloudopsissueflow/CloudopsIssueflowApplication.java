package com.vdatthai.cloudopsissueflow;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class CloudopsIssueflowApplication {

    public static void main(String[] args) {
        SpringApplication.run(CloudopsIssueflowApplication.class, args);
    }
}