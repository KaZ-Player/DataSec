package com.example.datasec.service;

import com.example.datasec.dto.LoginRequest;
import com.example.datasec.dto.SecurityEventResponse;
import com.example.datasec.model.*;
import com.example.datasec.repository.SecurityEventRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SecurityEventService {

    private final SecurityEventRepository securityEventRepository;
    private final UserService userService;

    public SecurityEventService(SecurityEventRepository securityEventRepository, UserService userService) {
        this.securityEventRepository = securityEventRepository;
        this.userService = userService;
    }

    public SecurityEventResponse login(LoginRequest request) {
        User user = userService.getUserEntityByUsername(request.getUsername());

        if (user.isBlocked()) {
            return createAndReturnEvent(
                    user,
                    UserAction.ACCOUNT_BLOCKED,
                    ThreatLevel.RED,
                    EventStatus.BLOCKED,
                    "Account is blocked. Access denied."
            );
        }

        if (user.getPassword().equals(request.getPassword())) {
            if (user.getFailedAttempts() > 0) {
                user.setFailedAttempts(0);
                userService.saveUser(user);

                return createAndReturnEvent(
                        user,
                        UserAction.LOGIN_SUCCESS,
                        ThreatLevel.YELLOW,
                        EventStatus.WARNING,
                        "Login successful after previous failed attempt."
                );
            } else {
                user.setFailedAttempts(0);
                userService.saveUser(user);

                return createAndReturnEvent(
                        user,
                        UserAction.LOGIN_SUCCESS,
                        ThreatLevel.GREEN,
                        EventStatus.ACTIVE,
                        "User logged in successfully."
                );
            }
        } else {
            int attempts = user.getFailedAttempts() + 1;
            user.setFailedAttempts(attempts);

            if (attempts >= 3) {
                user.setBlocked(true);
                userService.saveUser(user);

                return createAndReturnEvent(
                        user,
                        UserAction.UNAUTHORIZED_ACCESS,
                        ThreatLevel.RED,
                        EventStatus.BLOCKED,
                        "Too many failed attempts. Account has been blocked."
                );
            } else {
                userService.saveUser(user);

                return createAndReturnEvent(
                        user,
                        UserAction.LOGIN_FAILED,
                        ThreatLevel.YELLOW,
                        EventStatus.WARNING,
                        "Wrong password. Please try again."
                );
            }
        }
    }

    public List<SecurityEventResponse> getAllEvents() {
        return securityEventRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<SecurityEventResponse> getEventsByUsername(String username) {
        return securityEventRepository.findByUserUsername(username)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<SecurityEventResponse> getEventsByThreatLevel(ThreatLevel threatLevel) {
        return securityEventRepository.findByThreatLevel(threatLevel)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private SecurityEventResponse createAndReturnEvent(User user,
                                                       UserAction action,
                                                       ThreatLevel threatLevel,
                                                       EventStatus status,
                                                       String message) {

        SecurityEvent event = new SecurityEvent();
        event.setUser(user);
        event.setAction(action);
        event.setThreatLevel(threatLevel);
        event.setStatus(status);
        event.setMessage(message);
        event.setEventTime(LocalDateTime.now());

        SecurityEvent saved = securityEventRepository.save(event);
        return mapToResponse(saved);
    }

    private SecurityEventResponse mapToResponse(SecurityEvent event) {
        SecurityEventResponse response = new SecurityEventResponse();
        response.setId(event.getId());
        response.setUsername(event.getUser().getUsername());
        response.setAction(event.getAction());
        response.setThreatLevel(event.getThreatLevel());
        response.setStatus(event.getStatus());
        response.setMessage(event.getMessage());
        response.setEventTime(event.getEventTime());
        return response;
    }
}