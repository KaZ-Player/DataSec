package com.example.datasec.dto;

import com.example.datasec.model.EventStatus;
import com.example.datasec.model.ThreatLevel;

public class SecurityEventRequest {

    private String eventType;
    private String description;
    private String username;
    private ThreatLevel threatLevel;
    private EventStatus status;

    // getters & setters
    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public ThreatLevel getThreatLevel() { return threatLevel; }
    public void setThreatLevel(ThreatLevel threatLevel) { this.threatLevel = threatLevel; }

    public EventStatus getStatus() { return status; }
    public void setStatus(EventStatus status) { this.status = status; }
}
