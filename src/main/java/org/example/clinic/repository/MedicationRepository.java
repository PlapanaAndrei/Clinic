package org.example.clinic.repository;

import org.example.clinic.model.Medication;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicationRepository  extends JpaRepository<Medication, Long> {
    boolean existsByNameIgnoreCase(String name);
}
