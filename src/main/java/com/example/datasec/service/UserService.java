package com.example.datasec.service;

import com.example.datasec.dto.UserRequest;
import com.example.datasec.dto.UserResponse;
import com.example.datasec.exception.ResourceNotFoundException;
import com.example.datasec.model.User;
import com.example.datasec.model.UserRole;
import com.example.datasec.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse createUser(UserRequest request) {
        User user = new User();

        user.setFullName(request.getFullName());
        user.setAddress(request.getAddress());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setEmail(request.getEmail());
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setRole(request.getRole());
        user.setBlocked(false);
        user.setFailedAttempts(0);

        User saved = userRepository.save(user);
        return mapToResponse(saved);
    }

    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public User getUserEntityByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));
    }

    public UserResponse getUserByUsername(String username) {
        User user = getUserEntityByUsername(username);
        return mapToResponse(user);
    }

    public void saveUser(User user) {
        userRepository.save(user);
    }

    public UserResponse unlockUserByAdmin(String adminUsername, String targetUsername) {
        User admin = getUserEntityByUsername(adminUsername);

        if (admin.getRole() != UserRole.ADMIN) {
            throw new IllegalStateException("Only ADMIN can unlock users.");
        }

        User targetUser = getUserEntityByUsername(targetUsername);

        targetUser.setBlocked(false);
        targetUser.setFailedAttempts(0);

        User saved = userRepository.save(targetUser);

        return mapToResponse(saved);
    }

    private UserResponse mapToResponse(User user) {
        UserResponse response = new UserResponse();

        response.setId(user.getId());
        response.setFullName(user.getFullName());
        response.setAddress(user.getAddress());
        response.setPhoneNumber(user.getPhoneNumber());
        response.setEmail(user.getEmail());
        response.setUsername(user.getUsername());
        response.setRole(user.getRole());
        response.setBlocked(user.isBlocked());
        response.setFailedAttempts(user.getFailedAttempts());

        return response;
    }
}