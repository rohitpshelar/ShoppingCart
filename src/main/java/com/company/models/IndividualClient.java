package com.company.models;


public record IndividualClient(
        String clientId,
        String firstName,
        String lastName
) implements Client {


    @Override
    public String getClientId() {
        return clientId;
    }

    @Override
    public ClientType getType() {
        return ClientType.INDIVIDUAL;
    }
}