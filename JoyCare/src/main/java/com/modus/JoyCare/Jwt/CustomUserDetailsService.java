package com.modus.JoyCare.Jwt;

import com.modus.JoyCare.model.User;
import com.modus.JoyCare.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository repository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        User user = repository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));

        // Return Spring Security User object
        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword())   // BCrypt encoded
                .roles(normalizeRole(user.getRole())) // Add role
                .build();
    }

    // Normalize DB role
    private String normalizeRole(String role) {
        if (role == null || role.isBlank()) return "USER";

        // If stored as "ROLE_ADMIN" → convert to "ADMIN"
        if (role.startsWith("ROLE_")) {
            return role.substring(5);
        }

        // Else keep as is: USER, ADMIN
        return role;
    }
}
