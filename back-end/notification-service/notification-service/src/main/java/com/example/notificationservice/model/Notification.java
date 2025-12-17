package com.example.notificationservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long eventId; // ID de l'événement

    @Column(nullable = false)
    private Long participantId; // ID du participant

    @Column(nullable = false)
    private String recipientEmail;

    @Column(nullable = false)
    private String notificationType; // REGISTRATION, CANCELLATION, REMINDER, CONFIRMATION, UPDATE

    @Column(nullable = false)
    private String subject;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String message;

    @Column(nullable = false)
    private String status; // PENDING, SENT, FAILED

    @Column(columnDefinition = "TEXT")
    private String errorMessage;

    @Column
    private LocalDateTime sentDate;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(nullable = false)
    private LocalDateTime updatedAt = LocalDateTime.now();

}