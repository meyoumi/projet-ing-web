package com.example.participantservice.repository;

import com.example.participantservice.model.Participant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ParticipantRepository extends JpaRepository<Participant, Long> {

    // Trouver les participants d'un événement
    List<Participant> findByEventId(Long eventId);

    // Trouver les participants d'un utilisateur
    List<Participant> findByUserId(Long userId);

    // Trouver les participants par statut
    List<Participant> findByStatus(String status);

    // Trouver les participants d'un événement par statut
    List<Participant> findByEventIdAndStatus(Long eventId, String status);

    // Vérifier si un utilisateur est inscrit à un événement
    boolean existsByEventIdAndUserId(Long eventId, Long userId);

    // Trouver l'inscription d'un utilisateur à un événement
    Optional<Participant> findByEventIdAndUserId(Long eventId, Long userId);

    // Compter les participants d'un événement
    long countByEventId(Long eventId);

    // Compter les participants d'un événement par statut
    long countByEventIdAndStatus(Long eventId, String status);

    // Compter les participants inscrits d'un événement
    @Query("SELECT COUNT(p) FROM Participant p WHERE p.eventId = :eventId AND p.status = 'REGISTERED'")
    long countRegisteredParticipants(@Param("eventId") Long eventId);

    // Compter les participants qui ont assisté
    @Query("SELECT COUNT(p) FROM Participant p WHERE p.eventId = :eventId AND p.status = 'ATTENDED'")
    long countAttendedParticipants(@Param("eventId") Long eventId);

    // Compter les participants absents
    @Query("SELECT COUNT(p) FROM Participant p WHERE p.eventId = :eventId AND p.status = 'ABSENT'")
    long countAbsentParticipants(@Param("eventId") Long eventId);

    // Compter les participants annulés
    @Query("SELECT COUNT(p) FROM Participant p WHERE p.eventId = :eventId AND p.status = 'CANCELLED'")
    long countCancelledParticipants(@Param("eventId") Long eventId);

    // Trouver les participants d'un événement par email
    @Query("SELECT p FROM Participant p WHERE p.eventId = :eventId AND LOWER(p.email) LIKE LOWER(CONCAT('%', :email, '%'))")
    List<Participant> findByEventIdAndEmail(@Param("eventId") Long eventId, @Param("email") String email);

    // Trouver les participants d'un événement par nom
    @Query("SELECT p FROM Participant p WHERE p.eventId = :eventId AND (LOWER(p.firstName) LIKE LOWER(CONCAT('%', :name, '%')) OR LOWER(p.lastName) LIKE LOWER(CONCAT('%', :name, '%')))")
    List<Participant> findByEventIdAndName(@Param("eventId") Long eventId, @Param("name") String name);

}