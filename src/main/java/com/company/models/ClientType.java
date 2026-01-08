package com.company.models;


public enum ClientType {

    INDIVIDUAL("Individual Client"),
    PROFESSIONAL("Professional Client"),
    PROFESSIONAL_SMALL("Professional Small Company"),
    PROFESSIONAL_LARGE("Professional Large Company");

    private final String description;

    ClientType(String description) {
        this.description = description;
    }

    public static ClientType fromClient(Client client) {
        if (client instanceof IndividualClient) {
            return INDIVIDUAL;
        } else if (client instanceof ProfessionalClient professionalClient) {
            return professionalClient.isLargeCompany() ? PROFESSIONAL_LARGE : PROFESSIONAL_SMALL;
        }
        throw new IllegalArgumentException("Unknown client type: " + client.getClass());
    }

}