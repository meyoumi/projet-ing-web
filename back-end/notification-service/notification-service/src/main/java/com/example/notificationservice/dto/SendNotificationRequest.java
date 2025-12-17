package com.example.notificationservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SendNotificationRequest {

    private Long eventId;
    private Long participantId;
    private String recipientEmail;
    private String notificationType;
    private String subject;
    private String message;

}