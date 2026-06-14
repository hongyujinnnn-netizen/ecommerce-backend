package com.backend.ecommerce.service;

import com.backend.ecommerce.dto.AuthRequest;
import com.backend.ecommerce.dto.AuthResponse;
import com.backend.ecommerce.entity.User;
import com.backend.ecommerce.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public AuthResponse register(AuthRequest request) {
        Optional<User> existingUser = userRepository.findByEmail(request.getEmail());
        if (existingUser.isPresent()) {
            return new AuthResponse(false, "Email already in use.", null, null);
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword()); // In a real app, hash this!

        User savedUser = userRepository.save(user);
        return new AuthResponse(true, "Registration successful", savedUser.getId(), savedUser.getName());
    }

    public AuthResponse login(AuthRequest request) {
        Optional<User> userOpt = userRepository.findByEmail(request.getEmail());

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            // In a real app, compare hashed passwords.
            if (user.getPassword().equals(request.getPassword())) {
                return new AuthResponse(true, "Login successful", user.getId(), user.getName());
            }
        }
        return new AuthResponse(false, "Invalid email or password", null, null);
    }

    public java.util.List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
