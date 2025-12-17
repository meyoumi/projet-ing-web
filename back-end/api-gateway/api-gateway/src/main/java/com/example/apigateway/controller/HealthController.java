package com.example.gateway.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/health")
public class HealthController {

    @GetMapping
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "API Gateway");
        response.put("timestamp", System.currentTimeMillis());
        response.put("routes", new String[]{
                "GET /health - Vérifier la santé de la Gateway",
                "POST /auth/login - Connexion utilisateur",
                "POST /auth/register - Inscription utilisateur",
                "GET /events - Lister les événements",
                "POST /events - Créer un événement",
                "GET /participants - Lister les participants",
                "GET /notifications - Lister les notifications"
        });
        return ResponseEntity.ok(response);
    }

}