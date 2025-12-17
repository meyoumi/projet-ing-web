package com.example.eventservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EventDTO {

    private Long id;
    private String title;
    private String description;
    private String location;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private String eventType;
    private Integer maxParticipants;
    private Integer currentParticipants;
    private String status;
    private Long organizerId;
    private String imageUrl;
    private String videoUrl;
    private String documentUrl;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}