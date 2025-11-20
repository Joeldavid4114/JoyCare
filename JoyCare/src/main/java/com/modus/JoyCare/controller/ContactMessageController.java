package com.modus.JoyCare.controller;

import com.modus.JoyCare.model.ContactMessage;
import com.modus.JoyCare.service.ContactMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/contact")
public class ContactMessageController {

    @Autowired
    private ContactMessageService contactMessageService;

    @PostMapping("/send")
    public ResponseEntity<?> saveMessage(@RequestBody ContactMessage message) {

        contactMessageService.saveContactMessages(message);

        return ResponseEntity.ok("Message received successfully!");
    }
}
