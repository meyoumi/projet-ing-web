package com.example.participantservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ParticipantStatisticsDTO {

    private Long eventId;
    private Integer totalRegistered;
    private Integer totalCancelled;
    private Integer totalAttended;
    private Integer totalAbsent;
    private Double attendanceRate;

}