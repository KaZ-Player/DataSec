package com.example.datasec.controller;

import com.example.datasec.dto.LoginRequest;
import com.example.datasec.dto.SecurityEventResponse;
import com.example.datasec.model.ThreatLevel;
import com.example.datasec.service.SecurityEventService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/events")
@CrossOrigin
public class SecurityEventController {

    private final SecurityEventService securityEventService;

    public SecurityEventController(SecurityEventService securityEventService) {
        this.securityEventService = securityEventService;
    }

    @PostMapping("/login")
    public SecurityEventResponse login(@RequestBody LoginRequest request) {
        return securityEventService.login(request);
    }

    @GetMapping
    public List<SecurityEventResponse> getAllEvents() {
        return securityEventService.getAllEvents();
    }

    @GetMapping("/user/{username}")
    public List<SecurityEventResponse> getEventsByUsername(@PathVariable String username) {
        return securityEventService.getEventsByUsername(username);
    }

    @GetMapping("/threat/{level}")
    public List<SecurityEventResponse> getEventsByThreatLevel(@PathVariable ThreatLevel level) {
        return securityEventService.getEventsByThreatLevel(level);
    }
}