package com.cozyhavenstay.controller;

import com.cozyhavenstay.entity.User;
import com.cozyhavenstay.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Public endpoint for registration
    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
        // Password encoding and default role handled in service
        return userService.registerUser(user);
    }

    // Get user by ID (admin only if desired)
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    // List all users (admin only if desired)
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // Delete user (admin only if desired)
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "User deleted successfully!";
    }
}

