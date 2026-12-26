package org.example.clinic.dto;

import org.example.clinic.model.Medication;
import org.example.clinic.model.Prescription;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

public record PrescriptionResponse(Long id, Long appointmentId, String patientName, String doctorName, LocalDateTime issuedAt, String notes, List<MedicationResponse> medications) {
    public static PrescriptionResponse from(Prescription prescription){
        List<MedicationResponse> medication = prescription.getMedications().stream()
                .sorted(Comparator.comparing(Medication::getName))
                .map(MedicationResponse::from)
                .toList();
        return new PrescriptionResponse(prescription.getId(), prescription.getAppointment().getId(), prescription.getAppointment().getPatient().fullName(), prescription.getAppointment().getDoctor().fullName(), prescription.getIssuedAt(), prescription.getNotes(), medication );
    }
}
