package com.modus.JoyCare.service;

import com.modus.JoyCare.model.ContactMessage;
import com.modus.JoyCare.repository.ContactMessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ContactMessageService {

    @Autowired
    private ContactMessageRepository contactMessageRepository;

    public ContactMessage saveContactMessages(ContactMessage contactMessage){
        return contactMessageRepository.save(contactMessage);

    }
}
