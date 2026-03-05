package com.fixify.backend.service;

import com.fixify.backend.model.ServiceProvider;
import com.fixify.backend.repository.ProviderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProviderService {

    @Autowired
    private ProviderRepository providerRepository;

    public List<ServiceProvider> getProvidersByService(String serviceType) {
        return providerRepository.findByServiceType(serviceType);
    }

}