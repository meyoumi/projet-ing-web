package com.example.notificationservice.repository;

import com.example.notificationservice.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    // Trouver les notifications par événement
    List<Notification> findByEventId(Long eventId);

    // Trouver les notifications par participant
    List<Notification> findByParticipantId(Long participantId);

    // Trouver les notifications par statut
    List<Notification> findByStatus(String status);

    // Trouver les notifications par type
    List<Notification> findByNotificationType(String notificationType);

    // Trouver les notifications par email
    List<Notification> findByRecipientEmail(String recipientEmail);

    // Trouver les notifications d'un événement par statut
    List<Notification> findByEventIdAndStatus(Long eventId, String status);

    // Trouver les notifications d'un participant par statut
    List<Notification> findByParticipantIdAndStatus(Long participantId, String status);

    // Compter les notifications d'un événement
    long countByEventId(Long eventId);

    // Compter les notifications envoyées d'un événement
    @Query("SELECT COUNT(n) FROM Notification n WHERE n.eventId = :eventId AND n.status = 'SENT'")
    long countSentNotifications(@Param("eventId") Long eventId);

    // Compter les notifications échouées d'un événement
    @Query("SELECT COUNT(n) FROM Notification n WHERE n.eventId = :eventId AND n.status = 'FAILED'")
    long countFailedNotifications(@Param("eventId") Long eventId);

    // Compter les notifications en attente d'un événement
    @Query("SELECT COUNT(n) FROM Notification n WHERE n.eventId = :eventId AND n.status = 'PENDING'")
    long countPendingNotifications(@Param("eventId") Long eventId);

    // Trouver les notifications en attente
    @Query("SELECT n FROM Notification n WHERE n.status = 'PENDING' ORDER BY n.createdAt ASC")
    List<Notification> findPendingNotifications();

    // Trouver les notifications échouées
    @Query("SELECT n FROM Notification n WHERE n.status = 'FAILED' ORDER BY n.updatedAt DESC")
    List<Notification> findFailedNotifications();

    // Trouver les notifications d'un événement par type
    List<Notification> findByEventIdAndNotificationType(Long eventId, String notificationType);

}