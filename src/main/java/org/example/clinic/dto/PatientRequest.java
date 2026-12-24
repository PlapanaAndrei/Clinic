package org.example.clinic.dto;

import jakarta.validation.constraints.*;
import org.example.clinic.validation.ValidCnp;

import java.time.LocalDate;

public record PatientRequest(
        @NotBlank(message = "First name is required")
        String firstName,

        @NotBlank(message = "Last name is required")
        String lastName,

        @NotBlank(message = "CNP is required")
        @ValidCnp(message = "CNP is not valid")
        String cnp,

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        String email,

        @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Phone must contain 10-15 digits")
        String phone,

        @NotNull(message = "Birth date is required")
        @Past(message = "Birth date must be in the past")
        LocalDate birthDate
) {
}
