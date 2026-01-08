package com.company.repository.impl;



import com.company.models.*;
import com.company.repository.CartCalculationPort;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Component
public class InMemoryClientRepository implements CartCalculationPort {

    private final Map<String, Client> clients = new HashMap<>();

    public InMemoryClientRepository() {
        // Sample data
        clients.put("IND001", new IndividualClient("IND001", "John", "Doe"));
        clients.put("PRO001", new ProfessionalClient("PRO001", "TechCorp",
                Optional.of("BE123456789"), "1234567890", BigDecimal.valueOf(5_000_000)));
        clients.put("PRO002", new ProfessionalClient("PRO002", "MegaCorp",
                Optional.of("FR987654321"), "0987654321", BigDecimal.valueOf(15_000_000)));
    }

    @Override
    public Optional<Client> findClientById(String clientId) {
        return Optional.ofNullable(clients.get(clientId));
    }
}
