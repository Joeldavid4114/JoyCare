package com.modus.JoyCare.repository;

import com.modus.JoyCare.model.Services;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceRepository extends JpaRepository<Services,Long> {
}
