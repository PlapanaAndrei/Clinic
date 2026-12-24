package org.example.clinic.service;

import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.clinic.dto.PatientRequest;
import org.example.clinic.dto.PatientResponse;
import org.example.clinic.model.Patient;
import org.example.clinic.repository.PatientRepository;
import org.example.clinic.utils.ConflictException;
import org.example.clinic.utils.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    @Transactional
    public PatientResponse create(PatientRequest request){
        assertUnique(request, null);
        Patient patient = new Patient();
        applyRequest(patient, request);
        return PatientResponse.from(patientRepository.save(patient));
    }

    @Transactional(readOnly = true)
    public List<PatientResponse> findAll(){
        return patientRepository.findAll().stream().map(PatientResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public PatientResponse findById(Long id){
        return PatientResponse.from(getPatientOrThrow(id));
    }

    @Transactional
    public PatientResponse update(Long id, PatientRequest request){
        Patient patient = getPatientOrThrow(id);
        assertUnique(request, id);
        applyRequest(patient, request);
        return PatientResponse.from(patientRepository.save(patient));
    }

    @Transactional
    public void delete(Long id){
        patientRepository.delete(getPatientOrThrow(id));
    }

    private Patient getPatientOrThrow(Long id){
        return patientRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Patient", id));
    }

    private void assertUnique(PatientRequest request, Long selfId){
        patientRepository.findByCnp(request.cnp()).filter(existing -> !existing.getId().equals(selfId)).ifPresent(existing -> {
            throw new ConflictException("A patient with this CNP already exists");
        });
        patientRepository.findByEmail(request.email()).filter(existing -> !existing.getId().equals(selfId)).ifPresent(existing -> {
            throw new ConflictException("A patient with this ermail already exists");
        });
    }

    private void applyRequest(Patient patient, PatientRequest request){
        patient.setFirstName(request.firstName());
        patient.setLastName(request.lastName());
        patient.setCnp(request.cnp());
        patient.setEmail(request.email());
        patient.setPhone(request.phone());
        patient.setBirthDate(request.birthDate());
    }
}
