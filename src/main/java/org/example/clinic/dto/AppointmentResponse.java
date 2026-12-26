package org.example.clinic.dto;

import org.example.clinic.model.Appointment;
import org.example.clinic.model.AppointmentStatus;

import java.time.LocalDateTime;

public record AppointmentResponse(Long id, Long patientId, String patientName, Long doctorId, String doctorName, LocalDateTime dateTime, AppointmentStatus status, String reason) {

    public static AppointmentResponse from(Appointment appointment){
        return new AppointmentResponse(appointment.getId(), appointment.getPatient().getId(), appointment.getPatient().fullName(), appointment.getDoctor().getId(), appointment.getDoctor().fullName(), appointment.getDateTime(), appointment.getStatus(), appointment.getReason());
    }
}
