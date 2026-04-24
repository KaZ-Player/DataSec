package com.example.datasec.repository;

import com.example.datasec.model.SecurityEvent;
import com.example.datasec.model.ThreatLevel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SecurityEventRepository extends JpaRepository<SecurityEvent, Long> {
    List<SecurityEvent> findByThreatLevel(ThreatLevel threatLevel);
    List<SecurityEvent> findByUserUsername(String username);
}