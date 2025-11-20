package com.modus.JoyCare.repository;

import com.modus.JoyCare.model.ContactMessage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactMessageRepository  extends JpaRepository<ContactMessage,Long> {
}
