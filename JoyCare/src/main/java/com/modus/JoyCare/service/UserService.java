package com.modus.JoyCare.service;

import com.modus.JoyCare.exception.DuplicateUserException;
import com.modus.JoyCare.model.User;
import com.modus.JoyCare.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // -----------------------------
    // CREATE USER (Signup)
    // -----------------------------
    public User saveUser(User user) {

        // Check duplicate email
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new DuplicateUserException("User already exists with email: " + user.getEmail());
        }

        // Hash password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepository.save(user);
    }

    // -----------------------------
    // LOGIN
    // -----------------------------
    public User login(String email, String password) {
        Optional<User> optionalUser = userRepository.findByEmail(email);

        if (optionalUser.isEmpty()) {
            throw new RuntimeException("User not found");
        }

        User user = optionalUser.get();

        // Compare plain password with hashed password
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return user; // Controller / JWT service will generate token
    }

    // -----------------------------
    // OTHER METHODS
    // -----------------------------

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void deleteById(Long id) {
        userRepository.deleteById(id);
    }
}
