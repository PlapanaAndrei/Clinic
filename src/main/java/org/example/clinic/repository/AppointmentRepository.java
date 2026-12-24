package org.example.clinic.repository;

import org.example.clinic.model.Appointment;
import org.example.clinic.model.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    boolean existsByDoctorIdAndDateTimeAndStatus(Long doctorId, LocalDateTime dateTime, AppointmentStatus status);
    List<Appointment> findByPatientIdOrderByDateTime(Long patientId);
}
