package com.mediflow.bff.controller;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestClientException;

/**
 * Backend for Frontend (BFF) Controller
 * Provides aggregated endpoints for frontend consumption
 */
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class bffController {

    private static final Logger logger = LoggerFactory.getLogger(bffController.class);
    private final RestTemplate restTemplate;

    @Value("${microservice.resultados.url:http://localhost:8080}")
    private String resultadosBaseUrl;

    /**
     * Obtiene los resultados del microservicio downstream
     * @return Resultados del endpoint remoto
     */
    @GetMapping("/resultados")
    public ResponseEntity<Object> obtenerResultados() {
        try {
            logger.info("Fetching resultados from: {}/resultados", resultadosBaseUrl);
            
            String url = resultadosBaseUrl + "/resultados";
            Object resultados = restTemplate.getForObject(url, Object.class);
            
            logger.info("Successfully retrieved resultados");
            return ResponseEntity.ok(resultados);
        } catch (RestClientException e) {
            logger.error("Error fetching resultados from microservice", e);
            return ResponseEntity.status(503).build();
        }
    }

    /**
     * Health check endpoint
     * @return status ok
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("BFF service is healthy");
    }
}
