package com.example.eventservice.repository;

import com.example.eventservice.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {

    // Trouver les événements par organisateur
    List<Event> findByOrganizerId(Long organizerId);

    // Trouver les événements par type
    List<Event> findByEventType(String eventType);

    // Trouver les événements par statut
    List<Event> findByStatus(String status);

    // Trouver les événements par localisation
    List<Event> findByLocation(String location);

    // Recherche par titre (contient)
    @Query("SELECT e FROM Event e WHERE LOWER(e.title) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Event> searchByTitle(@Param("keyword") String keyword);

    // Recherche par description (contient)
    @Query("SELECT e FROM Event e WHERE LOWER(e.description) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Event> searchByDescription(@Param("keyword") String keyword);

    // Trouver les événements à venir
    @Query("SELECT e FROM Event e WHERE e.startDate > :now AND e.status = 'ACTIVE' ORDER BY e.startDate ASC")
    List<Event> findUpcomingEvents(@Param("now") LocalDateTime now);

    // Trouver les événements passés
    @Query("SELECT e FROM Event e WHERE e.endDate < :now ORDER BY e.endDate DESC")
    List<Event> findPastEvents(@Param("now") LocalDateTime now);

    // Trouver les événements par plage de dates
    @Query("SELECT e FROM Event e WHERE e.startDate BETWEEN :startDate AND :endDate ORDER BY e.startDate ASC")
    List<Event> findEventsBetweenDates(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    // Trouver les événements avec places disponibles
    @Query("SELECT e FROM Event e WHERE e.currentParticipants < e.maxParticipants AND e.status = 'ACTIVE'")
    List<Event> findEventsWithAvailableSpots();

    // Vérifier si un événement existe
    boolean existsByIdAndOrganizerId(Long eventId, Long organizerId);

}