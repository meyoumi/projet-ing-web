package com.example.notificationservice.controller;

import com.example.notificationservice.dto.NotificationDTO;
import com.example.notificationservice.dto.NotificationStatisticsDTO;
import com.example.notificationservice.dto.SendNotificationRequest;
import com.example.notificationservice.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class NotificationController {

    private final NotificationService notificationService;

    /**
     * POST /api/notifications - Envoyer une notification
     */
    @PostMapping
    public ResponseEntity<?> sendNotification(@RequestBody SendNotificationRequest request) {
        try {
            NotificationDTO notification = notificationService.sendNotification(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(notification);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erreur lors de l'envoi: " + e.getMessage());
        }
    }

    /**
     * GET /api/notifications - Recuperer toutes les notifications
     */
    @GetMapping
    public ResponseEntity<List<NotificationDTO>> getAllNotifications() {
        List<NotificationDTO> notifications = notificationService.getAllNotifications();
        return ResponseEntity.ok(notifications);
    }

    /**
     * GET /api/notifications/{id} - Recuperer une notification par ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getNotificationById(@PathVariable Long id) {
        try {
            NotificationDTO notification = notificationService.getNotificationById(id);
            return ResponseEntity.ok(notification);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Notification non trouvee: " + e.getMessage());
        }
    }

    /**
     * GET /api/notifications/event/{eventId} - Recuperer les notifications d'un evenement
     */
    @GetMapping("/event/{eventId}")
    public ResponseEntity<List<NotificationDTO>> getNotificationsByEvent(@PathVariable Long eventId) {
        List<NotificationDTO> notifications = notificationService.getNotificationsByEvent(eventId);
        return ResponseEntity.ok(notifications);
    }

    /**
     * GET /api/notifications/participant/{participantId} - Recuperer les notifications d'un participant
     */
    @GetMapping("/participant/{participantId}")
    public ResponseEntity<List<NotificationDTO>> getNotificationsByParticipant(@PathVariable Long participantId) {
        List<NotificationDTO> notifications = notificationService.getNotificationsByParticipant(participantId);
        return ResponseEntity.ok(notifications);
    }

    /**
     * GET /api/notifications/status/{status} - Recuperer les notifications par statut
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<NotificationDTO>> getNotificationsByStatus(@PathVariable String status) {
        List<NotificationDTO> notifications = notificationService.getNotificationsByStatus(status);
        return ResponseEntity.ok(notifications);
    }

    /**
     * GET /api/notifications/type/{type} - Recuperer les notifications par type
     */
    @GetMapping("/type/{type}")
    public ResponseEntity<List<NotificationDTO>> getNotificationsByType(@PathVariable String type) {
        List<NotificationDTO> notifications = notificationService.getNotificationsByType(type);
        return ResponseEntity.ok(notifications);
    }

    /**
     * GET /api/notifications/email/{email} - Recuperer les notifications par email
     */
    @GetMapping("/email/{email}")
    public ResponseEntity<List<NotificationDTO>> getNotificationsByEmail(@PathVariable String email) {
        List<NotificationDTO> notifications = notificationService.getNotificationsByEmail(email);
        return ResponseEntity.ok(notifications);
    }

    /**
     * GET /api/notifications/event/{eventId}/status/{status} - Recuperer les notifications d'un evenement par statut
     */
    @GetMapping("/event/{eventId}/status/{status}")
    public ResponseEntity<List<NotificationDTO>> getNotificationsByEventAndStatus(
            @PathVariable Long eventId,
            @PathVariable String status) {
        List<NotificationDTO> notifications = notificationService.getNotificationsByEventAndStatus(eventId, status);
        return ResponseEntity.ok(notifications);
    }

    /**
     * GET /api/notifications/pending - Recuperer les notifications en attente
     */
    @GetMapping("/pending")
    public ResponseEntity<List<NotificationDTO>> getPendingNotifications() {
        List<NotificationDTO> notifications = notificationService.getPendingNotifications();
        return ResponseEntity.ok(notifications);
    }

    /**
     * GET /api/notifications/failed - Recuperer les notifications echouees
     */
    @GetMapping("/failed")
    public ResponseEntity<List<NotificationDTO>> getFailedNotifications() {
        List<NotificationDTO> notifications = notificationService.getFailedNotifications();
        return ResponseEntity.ok(notifications);
    }

    /**
     * PATCH /api/notifications/{id}/sent - Marquer comme envoyee
     */
    @PatchMapping("/{id}/sent")
    public ResponseEntity<?> markAsSent(@PathVariable Long id) {
        try {
            NotificationDTO notification = notificationService.markAsSent(id);
            return ResponseEntity.ok(notification);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erreur: " + e.getMessage());
        }
    }

    /**
     * PATCH /api/notifications/{id}/failed - Marquer comme echouee
     */
    @PatchMapping("/{id}/failed")
    public ResponseEntity<?> markAsFailed(
            @PathVariable Long id,
            @RequestParam String errorMessage) {
        try {
            NotificationDTO notification = notificationService.markAsFailed(id, errorMessage);
            return ResponseEntity.ok(notification);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erreur: " + e.getMessage());
        }
    }

    /**
     * DELETE /api/notifications/{id} - Supprimer une notification
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteNotification(@PathVariable Long id) {
        try {
            notificationService.deleteNotification(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erreur lors de la suppression: " + e.getMessage());
        }
    }

    /**
     * GET /api/notifications/event/{eventId}/count - Compter les notifications
     */
    @GetMapping("/event/{eventId}/count")
    public ResponseEntity<Long> countNotifications(@PathVariable Long eventId) {
        long count = notificationService.countNotificationsByEvent(eventId);
        return ResponseEntity.ok(count);
    }

    /**
     * GET /api/notifications/event/{eventId}/statistics - Obtenir les statistiques
     */
    @GetMapping("/event/{eventId}/statistics")
    public ResponseEntity<?> getStatistics(@PathVariable Long eventId) {
        try {
            NotificationStatisticsDTO stats = notificationService.getNotificationStatistics(eventId);
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Erreur: " + e.getMessage());
        }
    }

}