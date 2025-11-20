package com.modus.JoyCare.controller;

import com.modus.JoyCare.Jwt.JwtService;
import com.modus.JoyCare.dtos.LoginRequest;
import com.modus.JoyCare.dtos.RegisterRequest;
import com.modus.JoyCare.dtos.AuthResponse;
import com.modus.JoyCare.model.User;
import com.modus.JoyCare.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private UserRepository userRepository;

    // --------------------------------------------
    // LOGIN
    // --------------------------------------------
    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Generate token with role + id + email
        String token = jwtService.generateToken(user);

        return new AuthResponse(token, user, "Login successful");
    }

    // --------------------------------------------
    // REGISTER
    // --------------------------------------------
    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // Default role
        user.setRole("USER");

        user.setPhone(request.getPhone());
        user.setAddress(request.getAddress());

        userRepository.save(user);

        String token = jwtService.generateToken(user);
        return new AuthResponse(token, user, "User registered successfully");
    }
}
