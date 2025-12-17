package com.example.eventservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EventStatisticsDTO {

    private Long eventId;
    private String eventTitle;
    private Integer totalParticipants;
    private Integer maxParticipants;
    private Integer availableSpots;
    private Double occupancyPercentage;
    private String status;

}