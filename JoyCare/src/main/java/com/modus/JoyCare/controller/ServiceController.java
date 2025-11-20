package com.modus.JoyCare.controller;

import com.modus.JoyCare.model.Services;
import com.modus.JoyCare.service.ServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/services")
public class ServiceController {

    @Autowired
    private ServiceService serviceService;

    @PostMapping("/addService")
    public ResponseEntity<Services> createService(@RequestBody Services ser) {
        return ResponseEntity.ok(serviceService.SaveService(ser));
    }

    @GetMapping("/allServices")
    public ResponseEntity<List<Services>> getAllServices() {
        return ResponseEntity.ok(serviceService.getAllServices());
    }

    // ⭐ THIS WAS MISSING (YOU COMMENTED IT OUT)
    @GetMapping("/{id}")
    public ResponseEntity<Services> getServiceById(@PathVariable Long id) {
        Services service = serviceService.getServiceById(id);
        return ResponseEntity.ok(service);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteService(@PathVariable Long id) {
        serviceService.deleteServices(id);
        return ResponseEntity.ok().build();
    }
}
