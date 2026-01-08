package com.company.repository;

import com.company.models.Client;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public interface CartCalculationPort {
    Optional<Client> findClientById(String clientId);
}