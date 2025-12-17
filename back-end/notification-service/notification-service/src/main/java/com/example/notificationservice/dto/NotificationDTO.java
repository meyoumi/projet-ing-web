package com.example.notificationservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotificationDTO {

    private Long id;
    private Long eventId;
    private Long participantId;
    private String recipientEmail;
    private String notificationType;
    private String subject;
    private String message;
    private String status;
    private String errorMessage;
    private LocalDateTime sentDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}