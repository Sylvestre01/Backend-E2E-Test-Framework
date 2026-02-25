package com.model;

public class UpdatePersonalDataRequestDTO {
    private String firstName;
    private String surname;
    private int personalId;

    public UpdatePersonalDataRequestDTO() {}

    public UpdatePersonalDataRequestDTO(String firstName, String surname, int personalId) {
        this.firstName = firstName;
        this.surname = surname;
        this.personalId = personalId;
    }

    // Getters and Setters
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public int getPersonalId() { return personalId; }
    public void setPersonalId(int personalId) { this.personalId = personalId; }
}
