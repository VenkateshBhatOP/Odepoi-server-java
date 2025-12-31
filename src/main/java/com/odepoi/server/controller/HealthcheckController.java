package com.odepoi.server.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.odepoi.server.service.Healthservice;

@RestController
@RequestMapping("/api/v1/health")
@CrossOrigin(origins = "*") // Allow all for dev
public class HealthcheckController {

    @Autowired
    private Healthservice healthservice;

    @GetMapping
    public ResponseEntity<String> healthCheck() {
        try {
            healthservice.connectToDatabase();
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error connecting to database!");
        }
        return ResponseEntity.status(200).body("Database connection successful!");
    }

}
