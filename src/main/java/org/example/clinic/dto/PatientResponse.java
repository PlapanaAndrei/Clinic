package org.example.clinic.dto;

import org.example.clinic.model.Patient;

import java.time.LocalDate;

public record PatientResponse(Long id, String firstName, String lastName, String cnp, String email, String phone, LocalDate birthDate) {
    public static PatientResponse from(Patient patient){
        return new PatientResponse(patient.getId(), patient.getFirstName(), patient.getLastName(), patient.getCnp(), patient.getEmail(), patient.getPhone(), patient.getBirthDate());
    }
}
