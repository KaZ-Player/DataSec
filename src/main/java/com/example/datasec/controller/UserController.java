package com.example.datasec.controller;

import com.example.datasec.dto.UserRequest;
import com.example.datasec.dto.UserResponse;
import com.example.datasec.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@CrossOrigin
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public UserResponse createUser(@RequestBody UserRequest request) {
        return userService.createUser(request);
    }

    @GetMapping
    public List<UserResponse> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{username}")
    public UserResponse getUserByUsername(@PathVariable String username) {
        return userService.getUserByUsername(username);
    }

    @PutMapping("/admin/{adminUsername}/unlock/{targetUsername}")
    public UserResponse unlockUserByAdmin(
            @PathVariable String adminUsername,
            @PathVariable String targetUsername
    ) {
        return userService.unlockUserByAdmin(adminUsername, targetUsername);
    }
}