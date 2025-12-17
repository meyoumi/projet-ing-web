package com.example.eventservice.controller;

import com.example.eventservice.dto.CreateEventRequest;
import com.example.eventservice.dto.EventDTO;
import com.example.eventservice.dto.EventStatisticsDTO;
import com.example.eventservice.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
//@CrossOrigin(origins = "*", maxAge = 3600)
public class EventController {

    private final EventService eventService;

    /**
     * POST /api/events - Créer un nouvel événement
     */
    @PostMapping
    public ResponseEntity<?> createEvent(
            @RequestBody CreateEventRequest request,
            @RequestHeader("X-User-Id") Long organizerId) {
        try {
            EventDTO event = eventService.createEvent(request, organizerId);
            return ResponseEntity.status(HttpStatus.CREATED).body(event);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erreur lors de la création de l'événement: " + e.getMessage());
        }
    }

    /**
     * GET /api/events - Récupérer tous les événements
     */
    @GetMapping
    public ResponseEntity<List<EventDTO>> getAllEvents() {
        List<EventDTO> events = eventService.getAllEvents();
        return ResponseEntity.ok(events);
    }

    /**
     * GET /api/events/{id} - Récupérer un événement par ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getEventById(@PathVariable Long id) {
        try {
            EventDTO event = eventService.getEventById(id);
            return ResponseEntity.ok(event);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Événement non trouvé: " + e.getMessage());
        }
    }

    /**
     * GET /api/events/organizer/{organizerId} - Récupérer les événements d'un organisateur
     */
    @GetMapping("/organizer/{organizerId}")
    public ResponseEntity<List<EventDTO>> getEventsByOrganizer(@PathVariable Long organizerId) {
        List<EventDTO> events = eventService.getEventsByOrganizer(organizerId);
        return ResponseEntity.ok(events);
    }

    /**
     * GET /api/events/type/{eventType} - Récupérer les événements par type
     */
    @GetMapping("/type/{eventType}")
    public ResponseEntity<List<EventDTO>> getEventsByType(@PathVariable String eventType) {
        List<EventDTO> events = eventService.getEventsByType(eventType);
        return ResponseEntity.ok(events);
    }

    /**
     * GET /api/events/location/{location} - Récupérer les événements par localisation
     */
    @GetMapping("/location/{location}")
    public ResponseEntity<List<EventDTO>> getEventsByLocation(@PathVariable String location) {
        List<EventDTO> events = eventService.getEventsByLocation(location);
        return ResponseEntity.ok(events);
    }

    /**
     * GET /api/events/search?keyword=... - Rechercher les événements
     */
    @GetMapping("/search")
    public ResponseEntity<List<EventDTO>> searchEvents(@RequestParam String keyword) {
        List<EventDTO> events = eventService.searchEvents(keyword);
        return ResponseEntity.ok(events);
    }

    /**
     * GET /api/events/upcoming - Récupérer les événements à venir
     */
    @GetMapping("/upcoming")
    public ResponseEntity<List<EventDTO>> getUpcomingEvents() {
        List<EventDTO> events = eventService.getUpcomingEvents();
        return ResponseEntity.ok(events);
    }

    /**
     * GET /api/events/past - Récupérer les événements passés
     */
    @GetMapping("/past")
    public ResponseEntity<List<EventDTO>> getPastEvents() {
        List<EventDTO> events = eventService.getPastEvents();
        return ResponseEntity.ok(events);
    }

    /**
     * PUT /api/events/{id} - Mettre à jour un événement
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateEvent(
            @PathVariable Long id,
            @RequestBody CreateEventRequest request,
            @RequestHeader("X-User-Id") Long organizerId) {
        try {
            EventDTO event = eventService.updateEvent(id, request, organizerId);
            return ResponseEntity.ok(event);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erreur lors de la mise à jour: " + e.getMessage());
        }
    }

    /**
     * DELETE /api/events/{id} - Supprimer un événement
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEvent(
            @PathVariable Long id,
            @RequestHeader("X-User-Id") Long organizerId) {
        try {
            eventService.deleteEvent(id, organizerId);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erreur lors de la suppression: " + e.getMessage());
        }
    }

    /**
     * PATCH /api/events/{id}/cancel - Annuler un événement
     */
    @PatchMapping("/{id}/cancel")
    public ResponseEntity<?> cancelEvent(
            @PathVariable Long id,
            @RequestHeader("X-User-Id") Long organizerId) {
        try {
            EventDTO event = eventService.cancelEvent(id, organizerId);
            return ResponseEntity.ok(event);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erreur lors de l'annulation: " + e.getMessage());
        }
    }

    /**
     * POST /api/events/{id}/increment-participants - Incrémenter les participants
     */
    @PostMapping("/{id}/increment-participants")
    public ResponseEntity<?> incrementParticipants(@PathVariable Long id) {
        try {
            eventService.incrementParticipants(id);
            return ResponseEntity.ok("Participant ajouté");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erreur: " + e.getMessage());
        }
    }

    /**
     * POST /api/events/{id}/decrement-participants - Décrémenter les participants
     */
    @PostMapping("/{id}/decrement-participants")
    public ResponseEntity<?> decrementParticipants(@PathVariable Long id) {
        try {
            eventService.decrementParticipants(id);
            return ResponseEntity.ok("Participant retiré");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erreur: " + e.getMessage());
        }
    }

    /**
     * GET /api/events/{id}/statistics - Obtenir les statistiques d'un événement
     */
    @GetMapping("/{id}/statistics")
    public ResponseEntity<?> getEventStatistics(@PathVariable Long id) {
        try {
            EventStatisticsDTO stats = eventService.getEventStatistics(id);
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Événement non trouvé: " + e.getMessage());
        }
    }

}