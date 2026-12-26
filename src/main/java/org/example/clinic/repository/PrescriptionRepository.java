package org.example.clinic.repository;

import org.example.clinic.model.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {
    boolean existsByAppointmentId(Long appointmentId);
    List<Prescription> findByAppointmentPatientId(Long patientId);
}
