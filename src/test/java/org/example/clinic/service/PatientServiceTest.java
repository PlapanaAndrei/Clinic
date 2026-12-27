package org.example.clinic.service;

import org.example.clinic.TestData;
import org.example.clinic.dto.PatientResponse;
import org.example.clinic.model.Patient;
import org.example.clinic.repository.PatientRepository;
import org.example.clinic.utils.ConflictException;
import org.example.clinic.utils.ResourceNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PatientServiceTest {

    @Mock
    private PatientRepository patientRepository;

    @InjectMocks
    private PatientService patientService;

    @Test
    void createShouldSaveAndReturnPatient(){
        when(patientRepository.save(any(Patient.class))).thenAnswer(invocation -> invocation.getArgument(0));

        PatientResponse response = patientService.create(TestData.patientRequest());

        assertEquals("Ion", response.firstName());
        assertEquals(TestData.VALID_CNP, response.cnp());
        verify(patientRepository).save(any(Patient.class));
    }

    @Test
    void createShouldRejectDuplicateCnp(){
        when(patientRepository.findByCnp(TestData.VALID_CNP)).thenReturn(Optional.of(TestData.patient()));

        assertThrows(ConflictException.class, () -> patientService.create(TestData.patientRequest()));
        verify(patientRepository, never()).save(any());
    }

    @Test
    void findByIdShouldThrowWhenMissing(){
        when(patientRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> patientService.findById(99L));
    }
}
