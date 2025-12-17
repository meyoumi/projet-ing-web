package com.example.notificationservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotificationStatisticsDTO {

    private Long eventId;
    private Long totalNotifications;
    private Long sentNotifications;
    private Long failedNotifications;
    private Long pendingNotifications;
    private Double successRate;

}