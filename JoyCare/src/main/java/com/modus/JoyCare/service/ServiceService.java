package com.modus.JoyCare.service;

import com.modus.JoyCare.model.Services;

import com.modus.JoyCare.repository.ServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

@Service
public class ServiceService {

    @Autowired
    private ServiceRepository serviceRepository;

    public Services SaveService(Services service){
        return serviceRepository.save(service);
    }

    public List<Services> getAllServices(){

        return serviceRepository.findAll();
    }

    public void deleteServices(Long id){

        serviceRepository.deleteById(id);
    }

    public Services getServiceById(Long id) {
        return serviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service not found with id: " + id));
    }



}
