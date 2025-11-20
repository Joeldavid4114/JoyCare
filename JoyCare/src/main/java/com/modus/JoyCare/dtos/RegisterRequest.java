package com.modus.JoyCare.dtos;

import lombok.Data;

@Data
public class RegisterRequest {

    private String name;
    private String email;
    private String password;
    private String role; // CLIENT, CAREGIVER, ADMIN
    private String phone;
    private String address;

}
