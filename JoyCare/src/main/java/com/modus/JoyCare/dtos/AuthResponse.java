package com.modus.JoyCare.dtos;

import com.modus.JoyCare.model.User;
import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private User user;
    private String message;
}


