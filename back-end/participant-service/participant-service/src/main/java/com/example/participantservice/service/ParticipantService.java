package com.example.participantservice.service;

import com.example.participantservice.dto.ParticipantDTO;
import com.example.participantservice.dto.ParticipantStatisticsDTO;
import com.example.participantservice.dto.RegisterParticipantRequest;
import com.example.participantservice.model.Participant;
import com.example.participantservice.repository.ParticipantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ParticipantService {

    private final ParticipantRepository participantRepository;

    /**
     * Inscrire un participant à un événement
     */
    public ParticipantDTO registerParticipant(RegisterParticipantRequest request) {
        // Vérifier si l'utilisateur est déjà inscrit
        if (participantRepository.existsByEventIdAndUserId(request.getEventId(), request.getUserId())) {
            throw new RuntimeException("L'utilisateur est déjà inscrit à cet événement");
        }

        Participant participant = new Participant();
        participant.setEventId(request.getEventId());
        participant.setUserId(request.getUserId());
        participant.setFirstName(request.getFirstName());
        participant.setLastName(request.getLastName());
        participant.setEmail(request.getEmail());
        participant.setPhoneNumber(request.getPhoneNumber());
        participant.setStatus("REGISTERED");
        participant.setNotes(request.getNotes());
        participant.setRegistrationDate(LocalDateTime.now());

        Participant savedParticipant = participantRepository.save(participant);
        return convertToDTO(savedParticipant);
    }

    /**
     * Récupérer tous les participants
     */
    public List<ParticipantDTO> getAllParticipants() {
        return participantRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupérer un participant par ID
     */
    public ParticipantDTO getParticipantById(Long id) {
        Participant participant = participantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Participant non trouvé"));
        return convertToDTO(participant);
    }

    /**
     * Récupérer les participants d'un événement
     */
    public List<ParticipantDTO> getParticipantsByEvent(Long eventId) {
        return participantRepository.findByEventId(eventId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupérer les participants d'un utilisateur
     */
    public List<ParticipantDTO> getParticipantsByUser(Long userId) {
        return participantRepository.findByUserId(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupérer les participants par statut
     */
    public List<ParticipantDTO> getParticipantsByStatus(String status) {
        return participantRepository.findByStatus(status).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupérer les participants d'un événement par statut
     */
    public List<ParticipantDTO> getParticipantsByEventAndStatus(Long eventId, String status) {
        return participantRepository.findByEventIdAndStatus(eventId, status).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Annuler l'inscription d'un participant
     */
    public ParticipantDTO cancelRegistration(Long participantId) {
        Participant participant = participantRepository.findById(participantId)
                .orElseThrow(() -> new RuntimeException("Participant non trouvé"));

        participant.setStatus("CANCELLED");
        participant.setCancellationDate(LocalDateTime.now());
        participant.setUpdatedAt(LocalDateTime.now());

        Participant updatedParticipant = participantRepository.save(participant);
        return convertToDTO(updatedParticipant);
    }

    /**
     * Marquer un participant comme présent
     */
    public ParticipantDTO markAsAttended(Long participantId) {
        Participant participant = participantRepository.findById(participantId)
                .orElseThrow(() -> new RuntimeException("Participant non trouvé"));

        participant.setStatus("ATTENDED");
        participant.setAttendanceDate(LocalDateTime.now());
        participant.setUpdatedAt(LocalDateTime.now());

        Participant updatedParticipant = participantRepository.save(participant);
        return convertToDTO(updatedParticipant);
    }

    /**
     * Marquer un participant comme absent
     */
    public ParticipantDTO markAsAbsent(Long participantId) {
        Participant participant = participantRepository.findById(participantId)
                .orElseThrow(() -> new RuntimeException("Participant non trouvé"));

        participant.setStatus("ABSENT");
        participant.setUpdatedAt(LocalDateTime.now());

        Participant updatedParticipant = participantRepository.save(participant);
        return convertToDTO(updatedParticipant);
    }

    /**
     * Mettre à jour les informations d'un participant
     */
    public ParticipantDTO updateParticipant(Long participantId, RegisterParticipantRequest request) {
        Participant participant = participantRepository.findById(participantId)
                .orElseThrow(() -> new RuntimeException("Participant non trouvé"));

        participant.setFirstName(request.getFirstName());
        participant.setLastName(request.getLastName());
        participant.setEmail(request.getEmail());
        participant.setPhoneNumber(request.getPhoneNumber());
        participant.setNotes(request.getNotes());
        participant.setUpdatedAt(LocalDateTime.now());

        Participant updatedParticipant = participantRepository.save(participant);
        return convertToDTO(updatedParticipant);
    }

    /**
     * Supprimer un participant
     */
    public void deleteParticipant(Long participantId) {
        Participant participant = participantRepository.findById(participantId)
                .orElseThrow(() -> new RuntimeException("Participant non trouvé"));
        participantRepository.delete(participant);
    }

    /**
     * Compter les participants d'un événement
     */
    public long countParticipantsByEvent(Long eventId) {
        return participantRepository.countByEventId(eventId);
    }

    /**
     * Compter les participants inscrits d'un événement
     */
    public long countRegisteredParticipants(Long eventId) {
        return participantRepository.countRegisteredParticipants(eventId);
    }

    /**
     * Compter les participants qui ont assisté
     */
    public long countAttendedParticipants(Long eventId) {
        return participantRepository.countAttendedParticipants(eventId);
    }

    /**
     * Compter les participants absents
     */
    public long countAbsentParticipants(Long eventId) {
        return participantRepository.countAbsentParticipants(eventId);
    }

    /**
     * Compter les participants annulés
     */
    public long countCancelledParticipants(Long eventId) {
        return participantRepository.countCancelledParticipants(eventId);
    }

    /**
     * Obtenir les statistiques des participants d'un événement
     */
    public ParticipantStatisticsDTO getParticipantStatistics(Long eventId) {
        long totalRegistered = participantRepository.countRegisteredParticipants(eventId);
        long totalAttended = participantRepository.countAttendedParticipants(eventId);
        long totalAbsent = participantRepository.countAbsentParticipants(eventId);
        long totalCancelled = participantRepository.countCancelledParticipants(eventId);

        double attendanceRate = 0;
        if (totalRegistered > 0) {
            attendanceRate = (double) totalAttended / totalRegistered * 100;
        }

        ParticipantStatisticsDTO stats = new ParticipantStatisticsDTO();
        stats.setEventId(eventId);
        stats.setTotalRegistered((int) totalRegistered);
        stats.setTotalAttended((int) totalAttended);
        stats.setTotalAbsent((int) totalAbsent);
        stats.setTotalCancelled((int) totalCancelled);
        stats.setAttendanceRate(Math.round(attendanceRate * 100.0) / 100.0);

        return stats;
    }

    /**
     * Vérifier si un utilisateur est inscrit à un événement
     */
    public boolean isUserRegistered(Long eventId, Long userId) {
        return participantRepository.existsByEventIdAndUserId(eventId, userId);
    }

    /**
     * Convertir Participant en ParticipantDTO
     */
    private ParticipantDTO convertToDTO(Participant participant) {
        ParticipantDTO dto = new ParticipantDTO();
        dto.setId(participant.getId());
        dto.setEventId(participant.getEventId());
        dto.setUserId(participant.getUserId());
        dto.setFirstName(participant.getFirstName());
        dto.setLastName(participant.getLastName());
        dto.setEmail(participant.getEmail());
        dto.setPhoneNumber(participant.getPhoneNumber());
        dto.setStatus(participant.getStatus());
        dto.setNotes(participant.getNotes());
        dto.setRegistrationDate(participant.getRegistrationDate());
        dto.setCancellationDate(participant.getCancellationDate());
        dto.setAttendanceDate(participant.getAttendanceDate());
        dto.setUpdatedAt(participant.getUpdatedAt());
        return dto;
    }

}