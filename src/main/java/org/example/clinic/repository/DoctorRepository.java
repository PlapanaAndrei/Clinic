package org.example.clinic.repository;

import org.example.clinic.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    boolean existsByEmail(String email);
    List<Doctor> findBySpecialtyNameIgnoreCase(String specialtyName);
}
