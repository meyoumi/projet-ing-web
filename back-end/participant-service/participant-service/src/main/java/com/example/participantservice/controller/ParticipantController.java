package com.example.participantservice.controller;

import com.example.participantservice.dto.ParticipantDTO;
import com.example.participantservice.dto.ParticipantStatisticsDTO;
import com.example.participantservice.dto.RegisterParticipantRequest;
import com.example.participantservice.service.ParticipantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/participants")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class ParticipantController {

    private final ParticipantService participantService;

    /**
     * POST /api/participants - Inscrire un participant
     */
    @PostMapping
    public ResponseEntity<?> registerParticipant(@RequestBody RegisterParticipantRequest request) {
        try {
            ParticipantDTO participant = participantService.registerParticipant(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(participant);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erreur lors de l'inscription: " + e.getMessage());
        }
    }

    /**
     * GET /api/participants - Recuperer tous les participants
     */
    @GetMapping
    public ResponseEntity<List<ParticipantDTO>> getAllParticipants() {
        List<ParticipantDTO> participants = participantService.getAllParticipants();
        return ResponseEntity.ok(participants);
    }

    /**
     * GET /api/participants/{id} - Recuperer un participant par ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getParticipantById(@PathVariable Long id) {
        try {
            ParticipantDTO participant = participantService.getParticipantById(id);
            return ResponseEntity.ok(participant);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Participant non trouve: " + e.getMessage());
        }
    }

    /**
     * GET /api/participants/event/{eventId} - Recuperer les participants d'un evenement
     */
    @GetMapping("/event/{eventId}")
    public ResponseEntity<List<ParticipantDTO>> getParticipantsByEvent(@PathVariable Long eventId) {
        List<ParticipantDTO> participants = participantService.getParticipantsByEvent(eventId);
        return ResponseEntity.ok(participants);
    }

    /**
     * GET /api/participants/user/{userId} - Recuperer les participants d'un utilisateur
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ParticipantDTO>> getParticipantsByUser(@PathVariable Long userId) {
        List<ParticipantDTO> participants = participantService.getParticipantsByUser(userId);
        return ResponseEntity.ok(participants);
    }

    /**
     * GET /api/participants/status/{status} - Recuperer les participants par statut
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<ParticipantDTO>> getParticipantsByStatus(@PathVariable String status) {
        List<ParticipantDTO> participants = participantService.getParticipantsByStatus(status);
        return ResponseEntity.ok(participants);
    }

    /**
     * GET /api/participants/event/{eventId}/status/{status} - Recuperer les participants d'un evenement par statut
     */
    @GetMapping("/event/{eventId}/status/{status}")
    public ResponseEntity<List<ParticipantDTO>> getParticipantsByEventAndStatus(
            @PathVariable Long eventId,
            @PathVariable String status) {
        List<ParticipantDTO> participants = participantService.getParticipantsByEventAndStatus(eventId, status);
        return ResponseEntity.ok(participants);
    }

    /**
     * PATCH /api/participants/{id}/cancel - Annuler l'inscription
     */
    @PatchMapping("/{id}/cancel")
    public ResponseEntity<?> cancelRegistration(@PathVariable Long id) {
        try {
            ParticipantDTO participant = participantService.cancelRegistration(id);
            return ResponseEntity.ok(participant);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erreur lors de l'annulation: " + e.getMessage());
        }
    }

    /**
     * PATCH /api/participants/{id}/attended - Marquer comme present
     */
    @PatchMapping("/{id}/attended")
    public ResponseEntity<?> markAsAttended(@PathVariable Long id) {
        try {
            ParticipantDTO participant = participantService.markAsAttended(id);
            return ResponseEntity.ok(participant);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erreur: " + e.getMessage());
        }
    }

    /**
     * PATCH /api/participants/{id}/absent - Marquer comme absent
     */
    @PatchMapping("/{id}/absent")
    public ResponseEntity<?> markAsAbsent(@PathVariable Long id) {
        try {
            ParticipantDTO participant = participantService.markAsAbsent(id);
            return ResponseEntity.ok(participant);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erreur: " + e.getMessage());
        }
    }

    /**
     * PUT /api/participants/{id} - Mettre a jour un participant
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateParticipant(
            @PathVariable Long id,
            @RequestBody RegisterParticipantRequest request) {
        try {
            ParticipantDTO participant = participantService.updateParticipant(id, request);
            return ResponseEntity.ok(participant);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erreur lors de la mise a jour: " + e.getMessage());
        }
    }

    /**
     * DELETE /api/participants/{id} - Supprimer un participant
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteParticipant(@PathVariable Long id) {
        try {
            participantService.deleteParticipant(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erreur lors de la suppression: " + e.getMessage());
        }
    }

    /**
     * GET /api/participants/event/{eventId}/count - Compter les participants
     */
    @GetMapping("/event/{eventId}/count")
    public ResponseEntity<Long> countParticipants(@PathVariable Long eventId) {
        long count = participantService.countParticipantsByEvent(eventId);
        return ResponseEntity.ok(count);
    }

    /**
     * GET /api/participants/event/{eventId}/statistics - Obtenir les statistiques
     */
    @GetMapping("/event/{eventId}/statistics")
    public ResponseEntity<?> getStatistics(@PathVariable Long eventId) {
        try {
            ParticipantStatisticsDTO stats = participantService.getParticipantStatistics(eventId);
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Erreur: " + e.getMessage());
        }
    }

    /**
     * GET /api/participants/check?eventId=1&userId=1 - Verifier l'inscription
     */
    @GetMapping("/check")
    public ResponseEntity<Boolean> isUserRegistered(
            @RequestParam Long eventId,
            @RequestParam Long userId) {
        boolean isRegistered = participantService.isUserRegistered(eventId, userId);
        return ResponseEntity.ok(isRegistered);
    }

}