package org.example.clinic.service;

import lombok.RequiredArgsConstructor;
import org.example.clinic.dto.MedicationRequest;
import org.example.clinic.dto.MedicationResponse;
import org.example.clinic.model.Medication;
import org.example.clinic.repository.MedicationRepository;
import org.example.clinic.utils.ConflictException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MedicationService {

    private final MedicationRepository medicationRepository;

    @Transactional
    public MedicationResponse create(MedicationRequest request){
        if (medicationRepository.existsByNameIgnoreCase(request.name())){
            throw new ConflictException("Medication already exists: " + request.name());
        }
        Medication medication = Medication.builder()
                .name(request.name())
                .activeSubstance(request.activeSubstance())
                .build();
        return MedicationResponse.from(medicationRepository.save(medication));
    }

    @Transactional(readOnly = true)
    public List<MedicationResponse> findAll(){
        return medicationRepository.findAll().stream().map(MedicationResponse::from).toList();
    }
}
