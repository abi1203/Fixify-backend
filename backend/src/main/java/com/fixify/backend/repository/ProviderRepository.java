package com.fixify.backend.repository;

import com.fixify.backend.model.ServiceProvider;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProviderRepository extends JpaRepository<ServiceProvider, Long> {

    List<ServiceProvider> findByServiceType(String serviceType);

    ServiceProvider findByEmail(String email);

}