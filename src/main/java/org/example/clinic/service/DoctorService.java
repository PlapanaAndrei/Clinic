package org.example.clinic.service;


import lombok.RequiredArgsConstructor;
import org.example.clinic.dto.DoctorRequest;
import org.example.clinic.dto.DoctorResponse;
import org.example.clinic.model.Doctor;
import org.example.clinic.model.Specialty;
import org.example.clinic.repository.DoctorRepository;
import org.example.clinic.repository.SpecialtyRepository;
import org.example.clinic.utils.ConflictException;
import org.example.clinic.utils.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final SpecialtyRepository specialtyRepository;

    @Transactional
    public DoctorResponse create(DoctorRequest request){
        if (doctorRepository.existsByEmail(request.email())){
            throw new ConflictException("A doctor with this email already exists");
        }
        Doctor doctor = Doctor.builder()
                .firstName((request.firstName()))
                .lastName(request.lastName())
                .email(request.email())
                .specialty(findOrCreateSpecialty(request.specialtyName()))
                .build();
        return DoctorResponse.from(doctorRepository.save(doctor));
    }

    @Transactional(readOnly = true)
    public List<DoctorResponse> findAll(String specialtyName){
        List<Doctor> doctors = specialtyName == null
                ? doctorRepository.findAll()
                : doctorRepository.findBySpecialtyNameIgnoreCase(specialtyName);
        return doctors.stream().map(DoctorResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public DoctorResponse findById(Long id){
        return doctorRepository.findById(id)
                .map(DoctorResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor", id));
    }

    private Specialty findOrCreateSpecialty(String name){
        String trimmedName = name.trim();
        return specialtyRepository.findByNameIgnoreCase(trimmedName)
                .orElseGet(() -> specialtyRepository.save(Specialty.builder().name(trimmedName).build()));
    }

}
