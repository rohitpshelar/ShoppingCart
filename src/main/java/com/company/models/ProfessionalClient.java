package com.company.models;


import java.math.BigDecimal;
import java.util.Optional;

public record ProfessionalClient(
        String clientId,
        String companyName,
        Optional<String> vatNumber,
        String businessRegistrationNumber,
        BigDecimal annualRevenue
) implements Client {

    @Override
    public String getClientId() {
        return clientId;
    }

    @Override
    public ClientType getType() {
        return ClientType.PROFESSIONAL;
    }

    public boolean isLargeCompany() {
        return annualRevenue.compareTo(BigDecimal.valueOf(10_000_000)) > 0;
    }

    public boolean isLargeCompany(BigDecimal threshold) {
        return annualRevenue.compareTo(threshold) > 0;
    }
}