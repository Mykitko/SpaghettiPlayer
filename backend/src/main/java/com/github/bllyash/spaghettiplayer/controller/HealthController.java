package com.github.bllyash.spaghettiplayer.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.bllyash.spaghettiplayer.dto.HealthResponse;



@RestController
public class HealthController {
    @GetMapping("/api/health")
    public HealthResponse checkHealth() {
        return new HealthResponse("UP");
    }
}
