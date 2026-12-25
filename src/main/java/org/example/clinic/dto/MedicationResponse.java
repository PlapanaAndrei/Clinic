package org.example.clinic.dto;

import org.example.clinic.model.Medication;

public record MedicationResponse(Long id, String name, String activeSubstance) {
    public static MedicationResponse from(Medication medication){
        return new MedicationResponse(medication.getId(), medication.getName(), medication.getActiveSubstance());
    }
}
