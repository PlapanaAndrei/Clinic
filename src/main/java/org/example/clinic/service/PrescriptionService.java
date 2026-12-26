package org.example.clinic.service;

import lombok.RequiredArgsConstructor;
import org.example.clinic.dto.PrescriptionRequest;
import org.example.clinic.dto.PrescriptionResponse;
import org.example.clinic.model.Appointment;
import org.example.clinic.model.AppointmentStatus;
import org.example.clinic.model.Medication;
import org.example.clinic.model.Prescription;
import org.example.clinic.repository.AppointmentRepository;
import org.example.clinic.repository.MedicationRepository;
import org.example.clinic.repository.PatientRepository;
import org.example.clinic.repository.PrescriptionRepository;
import org.example.clinic.utils.ConflictException;
import org.example.clinic.utils.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    private final AppointmentRepository appointmentRepository;
    private final MedicationRepository medicationRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public PrescriptionResponse create(PrescriptionRequest request) {
        Appointment appointment = appointmentRepository.findById(request.appointmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Appointment", request.appointmentId()));

        if (appointment.getStatus() != AppointmentStatus.COMPLETED){
            throw new ConflictException("A prescription can only be issued for a COMPLETE appointment");
        }
        if (prescriptionRepository.existsByAppointmentId(appointment.getId())){
            throw new ConflictException("A prescription already exists for appointment " + appointment.getId());
        }

        Prescription prescription = Prescription.builder()
                .appointment(appointment)
                .issuedAt(LocalDateTime.now())
                .notes((request.notes()))
                .medications(loadMedications(request.medicationIds()))
                .build();
        return PrescriptionResponse.from(prescriptionRepository.save(prescription));
    }

    @Transactional(readOnly = true)
    public PrescriptionResponse findByd(Long id){
        return prescriptionRepository.findById(id)
                .map(PrescriptionResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("Prescription", id));
    }

    @Transactional(readOnly = true)
    public List<PrescriptionResponse> findByPatient(Long patientId){
        if (!patientRepository.existsById(patientId)){
            throw new ResourceNotFoundException("Patient", patientId);
        }
        return prescriptionRepository.findByAppointmentPatientId(patientId).stream()
                .map(PrescriptionResponse::from)
                .toList();
    }
    private Set<Medication> loadMedications(List<Long> medicationIds){
        Set<Long> requestedIds = new HashSet<>(medicationIds);
        List<Medication> found = medicationRepository.findAllById(requestedIds);

        if (found.size() != requestedIds.size()){
            Set<Long> foundIds = found.stream().map(Medication::getId).collect(Collectors.toSet());
            requestedIds.removeAll(foundIds);
            throw new ResourceNotFoundException("Medication", requestedIds);
        }
        return new HashSet<>(found);
    }
}
