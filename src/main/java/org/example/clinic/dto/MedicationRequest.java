package org.example.clinic.dto;

import jakarta.validation.constraints.NotBlank;

public record MedicationRequest(
    @NotBlank(message = "Medication name is required")
    String name,

    @NotBlank(message = "Active substance is required")
    String activeSubstance) {
}
