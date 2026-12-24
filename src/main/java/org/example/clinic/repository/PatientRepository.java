package org.example.clinic.repository;

import org.example.clinic.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    Optional<Patient> findByCnp(String cnp);
    Optional<Patient> findByEmail(String email);
}
