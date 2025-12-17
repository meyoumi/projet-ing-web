package com.example.notificationservice.service;

import com.example.notificationservice.dto.NotificationDTO;
import com.example.notificationservice.dto.NotificationStatisticsDTO;
import com.example.notificationservice.dto.SendNotificationRequest;
import com.example.notificationservice.model.Notification;
import com.example.notificationservice.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;

    /**
     * Envoyer une notification
     */
    public NotificationDTO sendNotification(SendNotificationRequest request) {
        Notification notification = new Notification();
        notification.setEventId(request.getEventId());
        notification.setParticipantId(request.getParticipantId());
        notification.setRecipientEmail(request.getRecipientEmail());
        notification.setNotificationType(request.getNotificationType());
        notification.setSubject(request.getSubject());
        notification.setMessage(request.getMessage());
        notification.setStatus("PENDING");
        notification.setCreatedAt(LocalDateTime.now());
        notification.setUpdatedAt(LocalDateTime.now());

        Notification savedNotification = notificationRepository.save(notification);

        // Simuler l'envoi de l'email
        try {
            sendEmail(savedNotification);
            savedNotification.setStatus("SENT");
            savedNotification.setSentDate(LocalDateTime.now());
        } catch (Exception e) {
            savedNotification.setStatus("FAILED");
            savedNotification.setErrorMessage(e.getMessage());
        }

        Notification updatedNotification = notificationRepository.save(savedNotification);
        return convertToDTO(updatedNotification);
    }

    /**
     * Récupérer toutes les notifications
     */
    public List<NotificationDTO> getAllNotifications() {
        return notificationRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupérer une notification par ID
     */
    public NotificationDTO getNotificationById(Long id) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification non trouvée"));
        return convertToDTO(notification);
    }

    /**
     * Récupérer les notifications d'un événement
     */
    public List<NotificationDTO> getNotificationsByEvent(Long eventId) {
        return notificationRepository.findByEventId(eventId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupérer les notifications d'un participant
     */
    public List<NotificationDTO> getNotificationsByParticipant(Long participantId) {
        return notificationRepository.findByParticipantId(participantId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupérer les notifications par statut
     */
    public List<NotificationDTO> getNotificationsByStatus(String status) {
        return notificationRepository.findByStatus(status).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupérer les notifications par type
     */
    public List<NotificationDTO> getNotificationsByType(String notificationType) {
        return notificationRepository.findByNotificationType(notificationType).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupérer les notifications par email
     */
    public List<NotificationDTO> getNotificationsByEmail(String email) {
        return notificationRepository.findByRecipientEmail(email).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupérer les notifications d'un événement par statut
     */
    public List<NotificationDTO> getNotificationsByEventAndStatus(Long eventId, String status) {
        return notificationRepository.findByEventIdAndStatus(eventId, status).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupérer les notifications en attente
     */
    public List<NotificationDTO> getPendingNotifications() {
        return notificationRepository.findPendingNotifications().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupérer les notifications échouées
     */
    public List<NotificationDTO> getFailedNotifications() {
        return notificationRepository.findFailedNotifications().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Marquer une notification comme envoyée
     */
    public NotificationDTO markAsSent(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification non trouvée"));

        notification.setStatus("SENT");
        notification.setSentDate(LocalDateTime.now());
        notification.setUpdatedAt(LocalDateTime.now());

        Notification updatedNotification = notificationRepository.save(notification);
        return convertToDTO(updatedNotification);
    }

    /**
     * Marquer une notification comme échouée
     */
    public NotificationDTO markAsFailed(Long notificationId, String errorMessage) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification non trouvée"));

        notification.setStatus("FAILED");
        notification.setErrorMessage(errorMessage);
        notification.setUpdatedAt(LocalDateTime.now());

        Notification updatedNotification = notificationRepository.save(notification);
        return convertToDTO(updatedNotification);
    }

    /**
     * Supprimer une notification
     */
    public void deleteNotification(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification non trouvée"));
        notificationRepository.delete(notification);
    }

    /**
     * Compter les notifications d'un événement
     */
    public long countNotificationsByEvent(Long eventId) {
        return notificationRepository.countByEventId(eventId);
    }

    /**
     * Compter les notifications envoyées d'un événement
     */
    public long countSentNotifications(Long eventId) {
        return notificationRepository.countSentNotifications(eventId);
    }

    /**
     * Compter les notifications échouées d'un événement
     */
    public long countFailedNotifications(Long eventId) {
        return notificationRepository.countFailedNotifications(eventId);
    }

    /**
     * Compter les notifications en attente d'un événement
     */
    public long countPendingNotifications(Long eventId) {
        return notificationRepository.countPendingNotifications(eventId);
    }

    /**
     * Obtenir les statistiques des notifications d'un événement
     */
    public NotificationStatisticsDTO getNotificationStatistics(Long eventId) {
        long totalNotifications = notificationRepository.countByEventId(eventId);
        long sentNotifications = notificationRepository.countSentNotifications(eventId);
        long failedNotifications = notificationRepository.countFailedNotifications(eventId);
        long pendingNotifications = notificationRepository.countPendingNotifications(eventId);

        double successRate = 0;
        if (totalNotifications > 0) {
            successRate = (double) sentNotifications / totalNotifications * 100;
        }

        NotificationStatisticsDTO stats = new NotificationStatisticsDTO();
        stats.setEventId(eventId);
        stats.setTotalNotifications(totalNotifications);
        stats.setSentNotifications(sentNotifications);
        stats.setFailedNotifications(failedNotifications);
        stats.setPendingNotifications(pendingNotifications);
        stats.setSuccessRate(Math.round(successRate * 100.0) / 100.0);

        return stats;
    }

    /**
     * Envoyer un email (simulation)
     */
    private void sendEmail(Notification notification) {
        // Simulation de l'envoi d'email
        System.out.println("Envoi d'email à: " + notification.getRecipientEmail());
        System.out.println("Sujet: " + notification.getSubject());
        System.out.println("Message: " + notification.getMessage());

        // En production, vous utiliseriez JavaMailSender ou un service d'email
    }

    /**
     * Convertir Notification en NotificationDTO
     */
    private NotificationDTO convertToDTO(Notification notification) {
        NotificationDTO dto = new NotificationDTO();
        dto.setId(notification.getId());
        dto.setEventId(notification.getEventId());
        dto.setParticipantId(notification.getParticipantId());
        dto.setRecipientEmail(notification.getRecipientEmail());
        dto.setNotificationType(notification.getNotificationType());
        dto.setSubject(notification.getSubject());
        dto.setMessage(notification.getMessage());
        dto.setStatus(notification.getStatus());
        dto.setErrorMessage(notification.getErrorMessage());
        dto.setSentDate(notification.getSentDate());
        dto.setCreatedAt(notification.getCreatedAt());
        dto.setUpdatedAt(notification.getUpdatedAt());
        return dto;
    }

}