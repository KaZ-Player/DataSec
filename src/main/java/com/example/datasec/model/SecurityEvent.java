package com.example.datasec.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "security_events")
public class SecurityEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime eventTime;

    @Enumerated(EnumType.STRING)
    private UserAction action;

    @Enumerated(EnumType.STRING)
    private ThreatLevel threatLevel;

    @Enumerated(EnumType.STRING)
    private EventStatus status;

    private String message;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public SecurityEvent() {
    }

    public SecurityEvent(Long id, LocalDateTime eventTime, UserAction action,
                         ThreatLevel threatLevel, EventStatus status,
                         String message, User user) {
        this.id = id;
        this.eventTime = eventTime;
        this.action = action;
        this.threatLevel = threatLevel;
        this.status = status;
        this.message = message;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getEventTime() {
        return eventTime;
    }

    public void setEventTime(LocalDateTime eventTime) {
        this.eventTime = eventTime;
    }

    public void setId(Long id) {
        this.id = id;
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

    public User getUser() {
        return user;
    }

    public void setUser(User username) {
        this.user = username;
    }
}