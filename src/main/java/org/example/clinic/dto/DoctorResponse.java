package org.example.clinic.dto;

import org.example.clinic.model.Doctor;

public record DoctorResponse(Long id, String firstName, String lastName, String email, String specialty) {
    public static DoctorResponse from(Doctor doctor){
        return new DoctorResponse(doctor.getId(), doctor.getFirstName(), doctor.getLastName(), doctor.getEmail(), doctor.getSpecialty().getName());
    };
}
