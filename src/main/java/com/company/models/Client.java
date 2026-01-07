package com.company.models;

import org.springframework.stereotype.Component;

@Component
public sealed interface Client permits IndividualClient, ProfessionalClient {
    String getClientId();
    ClientType getType();

    enum ClientType {
        INDIVIDUAL,
        PROFESSIONAL
    }

}