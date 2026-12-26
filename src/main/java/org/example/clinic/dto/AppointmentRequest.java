package org.example.clinic.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record AppointmentRequest(
        @NotNull(message = "Patient id is required")
        Long patientId,

        @NotNull(message = "Doctor id is required")
        Long doctorId,

        @NotNull(message = "Date and time are required")
        @Future(message = "Appointment must be in the future")
        LocalDateTime dateTime,

        @NotBlank(message = "Reason is required")
        String reason) {
}
