package com.example.participantservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "participants")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Participant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long eventId; // ID de l'événement (Event Service)

    @Column(nullable = false)
    private Long userId; // ID de l'utilisateur (Auth Service)

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String phoneNumber;

    @Column(nullable = false)
    private String status; // REGISTERED, CANCELLED, ATTENDED, ABSENT

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column(nullable = false, updatable = false)
    private LocalDateTime registrationDate = LocalDateTime.now();

    @Column
    private LocalDateTime cancellationDate;

    @Column
    private LocalDateTime attendanceDate;

    @Column(nullable = false)
    private LocalDateTime updatedAt = LocalDateTime.now();

}