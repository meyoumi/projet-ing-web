package com.example.eventservice.service;

import com.example.eventservice.dto.CreateEventRequest;
import com.example.eventservice.dto.EventDTO;
import com.example.eventservice.dto.EventStatisticsDTO;
import com.example.eventservice.model.Event;
import com.example.eventservice.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;

    /**
     * Créer un nouvel événement
     */
    public EventDTO createEvent(CreateEventRequest request, Long organizerId) {
        Event event = new Event();
        event.setTitle(request.getTitle());
        event.setDescription(request.getDescription());
        event.setLocation(request.getLocation());
        event.setStartDate(request.getStartDate());
        event.setEndDate(request.getEndDate());
        event.setEventType(request.getEventType());
        event.setMaxParticipants(request.getMaxParticipants());
        event.setImageUrl(request.getImageUrl());
        event.setVideoUrl(request.getVideoUrl());
        event.setDocumentUrl(request.getDocumentUrl());
        event.setOrganizerId(organizerId);
        event.setStatus("ACTIVE");
        event.setCurrentParticipants(0);

        Event savedEvent = eventRepository.save(event);
        return convertToDTO(savedEvent);
    }

    /**
     * Récupérer tous les événements
     */
    public List<EventDTO> getAllEvents() {
        return eventRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupérer un événement par ID
     */
    public EventDTO getEventById(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Événement non trouvé"));
        return convertToDTO(event);
    }

    /**
     * Récupérer les événements d'un organisateur
     */
    public List<EventDTO> getEventsByOrganizer(Long organizerId) {
        return eventRepository.findByOrganizerId(organizerId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupérer les événements par type
     */
    public List<EventDTO> getEventsByType(String eventType) {
        return eventRepository.findByEventType(eventType).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupérer les événements par localisation
     */
    public List<EventDTO> getEventsByLocation(String location) {
        return eventRepository.findByLocation(location).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Rechercher les événements par mot-clé
     */
    public List<EventDTO> searchEvents(String keyword) {
        List<Event> results = eventRepository.searchByTitle(keyword);
        results.addAll(eventRepository.searchByDescription(keyword));
        return results.stream()
                .distinct()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupérer les événements à venir
     */
    public List<EventDTO> getUpcomingEvents() {
        return eventRepository.findUpcomingEvents(LocalDateTime.now()).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupérer les événements passés
     */
    public List<EventDTO> getPastEvents() {
        return eventRepository.findPastEvents(LocalDateTime.now()).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Mettre à jour un événement
     */
    public EventDTO updateEvent(Long id, CreateEventRequest request, Long organizerId) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Événement non trouvé"));

        // Vérifier que l'utilisateur est l'organisateur
        if (!event.getOrganizerId().equals(organizerId)) {
            throw new RuntimeException("Vous n'êtes pas autorisé à modifier cet événement");
        }

        event.setTitle(request.getTitle());
        event.setDescription(request.getDescription());
        event.setLocation(request.getLocation());
        event.setStartDate(request.getStartDate());
        event.setEndDate(request.getEndDate());
        event.setEventType(request.getEventType());
        event.setMaxParticipants(request.getMaxParticipants());
        event.setImageUrl(request.getImageUrl());
        event.setVideoUrl(request.getVideoUrl());
        event.setDocumentUrl(request.getDocumentUrl());
        event.setUpdatedAt(LocalDateTime.now());

        Event updatedEvent = eventRepository.save(event);
        return convertToDTO(updatedEvent);
    }

    /**
     * Supprimer un événement
     */
    public void deleteEvent(Long id, Long organizerId) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Événement non trouvé"));

        // Vérifier que l'utilisateur est l'organisateur
        if (!event.getOrganizerId().equals(organizerId)) {
            throw new RuntimeException("Vous n'êtes pas autorisé à supprimer cet événement");
        }

        eventRepository.delete(event);
    }

    /**
     * Annuler un événement
     */
    public EventDTO cancelEvent(Long id, Long organizerId) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Événement non trouvé"));

        // Vérifier que l'utilisateur est l'organisateur
        if (!event.getOrganizerId().equals(organizerId)) {
            throw new RuntimeException("Vous n'êtes pas autorisé à annuler cet événement");
        }

        event.setStatus("CANCELLED");
        event.setUpdatedAt(LocalDateTime.now());
        Event updatedEvent = eventRepository.save(event);
        return convertToDTO(updatedEvent);
    }

    /**
     * Incrémenter le nombre de participants
     */
    public void incrementParticipants(Long eventId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Événement non trouvé"));

        if (event.getCurrentParticipants() < event.getMaxParticipants()) {
            event.setCurrentParticipants(event.getCurrentParticipants() + 1);
            event.setUpdatedAt(LocalDateTime.now());
            eventRepository.save(event);
        } else {
            throw new RuntimeException("Événement complet");
        }
    }

    /**
     * Décrémenter le nombre de participants
     */
    public void decrementParticipants(Long eventId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Événement non trouvé"));

        if (event.getCurrentParticipants() > 0) {
            event.setCurrentParticipants(event.getCurrentParticipants() - 1);
            event.setUpdatedAt(LocalDateTime.now());
            eventRepository.save(event);
        }
    }

    /**
     * Obtenir les statistiques d'un événement
     */
    public EventStatisticsDTO getEventStatistics(Long eventId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Événement non trouvé"));

        int availableSpots = event.getMaxParticipants() - event.getCurrentParticipants();
        double occupancyPercentage = (double) event.getCurrentParticipants() / event.getMaxParticipants() * 100;

        EventStatisticsDTO stats = new EventStatisticsDTO();
        stats.setEventId(event.getId());
        stats.setEventTitle(event.getTitle());
        stats.setTotalParticipants(event.getCurrentParticipants());
        stats.setMaxParticipants(event.getMaxParticipants());
        stats.setAvailableSpots(availableSpots);
        stats.setOccupancyPercentage(Math.round(occupancyPercentage * 100.0) / 100.0);
        stats.setStatus(event.getStatus());

        return stats;
    }

    /**
     * Convertir Event en EventDTO
     */
    private EventDTO convertToDTO(Event event) {
        EventDTO dto = new EventDTO();
        dto.setId(event.getId());
        dto.setTitle(event.getTitle());
        dto.setDescription(event.getDescription());
        dto.setLocation(event.getLocation());
        dto.setStartDate(event.getStartDate());
        dto.setEndDate(event.getEndDate());
        dto.setEventType(event.getEventType());
        dto.setMaxParticipants(event.getMaxParticipants());
        dto.setCurrentParticipants(event.getCurrentParticipants());
        dto.setStatus(event.getStatus());
        dto.setOrganizerId(event.getOrganizerId());
        dto.setImageUrl(event.getImageUrl());
        dto.setVideoUrl(event.getVideoUrl());
        dto.setDocumentUrl(event.getDocumentUrl());
        dto.setCreatedAt(event.getCreatedAt());
        dto.setUpdatedAt(event.getUpdatedAt());
        return dto;
    }

}