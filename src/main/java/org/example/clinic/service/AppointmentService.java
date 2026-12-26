package org.example.clinic.service;

import lombok.RequiredArgsConstructor;
import org.example.clinic.dto.AppointmentRequest;
import org.example.clinic.dto.AppointmentResponse;
import org.example.clinic.model.Appointment;
import org.example.clinic.model.AppointmentStatus;
import org.example.clinic.model.Doctor;
import org.example.clinic.model.Patient;
import org.example.clinic.repository.AppointmentRepository;
import org.example.clinic.repository.DoctorRepository;
import org.example.clinic.repository.PatientRepository;
import org.example.clinic.utils.ConflictException;
import org.example.clinic.utils.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    @Transactional
    public AppointmentResponse create(AppointmentRequest request){
        Patient patient = patientRepository.findById(request.patientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient", request.patientId()));
        Doctor doctor = doctorRepository.findById(request.doctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor", request.doctorId()));

        if (appointmentRepository.existsByDoctorIdAndDateTimeAndStatus(doctor.getId(), request.dateTime(), AppointmentStatus.SCHEDULED)){
            throw new ConflictException("Doctor is already booked at " + request.dateTime());
        }

        Appointment appointment = Appointment.builder()
                .patient(patient)
                .doctor(doctor)
                .dateTime(request.dateTime())
                .status(AppointmentStatus.SCHEDULED)
                .reason(request.reason())
                .build();
        return AppointmentResponse.from(appointmentRepository.save(appointment));
    }

    @Transactional(readOnly = true)
    public AppointmentResponse findById(Long id){
        return AppointmentResponse.from(getAppointmentOrThrow(id));
    }

    @Transactional(readOnly = true)
    public List<AppointmentResponse> findByPatient(Long patientId) {
        if (!patientRepository.existsById(patientId)){
            throw new ResourceNotFoundException("Patient", patientId);
        }
        return appointmentRepository.findByPatientIdOrderByDateTime(patientId).stream()
                .map(AppointmentResponse::from)
                .toList();
    }

    @Transactional
    public AppointmentResponse complete(Long id){
        return changeStatus(id, AppointmentStatus.COMPLETED);
    }

    @Transactional
    public AppointmentResponse cancel(Long id){
        return changeStatus(id, AppointmentStatus.CANCELLED);
    }

    private AppointmentResponse changeStatus(Long id, AppointmentStatus newStatus){
        Appointment appointment = getAppointmentOrThrow(id);
        if (appointment.getStatus() != AppointmentStatus.SCHEDULED){
            throw new ConflictException("Only SCHEDULED appointments can be changed, current status:" + appointment.getStatus());
        }
        appointment.setStatus(newStatus);
        return AppointmentResponse.from(appointmentRepository.save(appointment));
    }
    private Appointment getAppointmentOrThrow(Long id){
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment", id));
    }
}
