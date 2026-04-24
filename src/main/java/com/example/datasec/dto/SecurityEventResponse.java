package com.example.datasec.dto;

import com.example.datasec.model.EventStatus;
import com.example.datasec.model.ThreatLevel;
import com.example.datasec.model.UserAction;

import java.time.LocalDateTime;

public class SecurityEventResponse {

    private Long id;
    private String username;
    private UserAction action;
    private ThreatLevel threatLevel;
    private EventStatus status;
    private String message;
    private LocalDateTime eventTime;

    public SecurityEventResponse() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public UserAction getAction() {
        return action;
    }

    public void setAction(UserAction action) {
        this.action = action;
    }

    public ThreatLevel getThreatLevel() {
        return threatLevel;
    }

    public void setThreatLevel(ThreatLevel threatLevel) {
        this.threatLevel = threatLevel;
    }

    public EventStatus getStatus() {
        return status;
    }

    public void setStatus(EventStatus status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String description) {
        this.message = description;
    }

    public LocalDateTime getEventTime() {
        return eventTime;
    }

    public void setEventTime(LocalDateTime eventTime) {
        this.eventTime = eventTime;
    }
}