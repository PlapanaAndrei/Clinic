package org.example.clinic.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record PrescriptionRequest(
        @NotNull(message = "Appointment id is required")
        Long appointmentId,

        @NotEmpty(message = "At least one medication is required")
        List<Long> medicationIds,

        String notes) {
}
