package com.email.notificationService.bean;

import lombok.Data;

@Data
public class EmailDetails {
    private String recipient;
    private String message_body;
    private String subject;
}
