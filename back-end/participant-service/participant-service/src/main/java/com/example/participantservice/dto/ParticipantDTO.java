package com.example.participantservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ParticipantDTO {

    private Long id;
    private Long eventId;
    private Long userId;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String status;
    private String notes;
    private LocalDateTime registrationDate;
    private LocalDateTime cancellationDate;
    private LocalDateTime attendanceDate;
    private LocalDateTime updatedAt;

}