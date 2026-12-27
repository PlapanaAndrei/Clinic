package org.example.clinic;

import org.example.clinic.dto.PatientRequest;
import org.example.clinic.model.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

public final class TestData {

    public static final String VALID_CNP = "5001011345676";
    public static final LocalDateTime FUTURE = LocalDateTime.of(2099, 1,15, 10, 0);

    private TestData(){
    }

    public static Patient patient(){
        return Patient.builder().id(1L).firstName("Ion").lastName("Popescu").cnp(VALID_CNP).email("ion@example.com").phone("0722123456").birthDate(LocalDate.of(2000, 1, 1)).build();
    }

    public static PatientRequest patientRequest(){
        return new PatientRequest("Ion", "Popescu", VALID_CNP, "ion@example.com", "0722123456", LocalDate.of(2000, 1, 1));
    }

    public static Doctor doctor(){
        Specialty specialty = Specialty.builder().id(1L).name("Cardiology").build();
        return Doctor.builder().id(1L).firstName("Maria").lastName("Ionescu").email("maria@clinic.com").specialty(specialty).build();
    }

    public static Medication medication(Long id, String name){
        return Medication.builder().id(id).name(name).activeSubstance("Substance " + id).build();
    }

    public static Appointment appointment(AppointmentStatus status){
        return Appointment.builder().id(1L).patient(patient()).doctor(doctor()).dateTime(FUTURE).status(status).reason("Check-up").build();
    }
}
