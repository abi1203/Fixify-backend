package com.fixify.backend.controller;

import com.fixify.backend.model.ServiceProvider;
import com.fixify.backend.repository.ProviderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/providers")
public class ProviderController {

    @Autowired
    private ProviderRepository providerRepository;

    @GetMapping("/{serviceType}")
    public List<ServiceProvider> getProvidersByService(@PathVariable String serviceType) {
        return providerRepository.findByServiceType(serviceType);
    }
}