package org.example.clinic.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.clinic.dto.PatientRequest;
import org.example.clinic.dto.PatientResponse;
import org.example.clinic.service.PatientService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
@Tag(name = "Patients", description = "Register and manage the clinic's patients")
public class PatientController {
    private final PatientService patientService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Register a patient", description = "Returns 400 for invalid data and 409 if CNP or email already exists")
    public PatientResponse create(@Valid @RequestBody PatientRequest request){
        return patientService.create(request);
    }

    @GetMapping
    @Operation(summary = "List all patients")
    public List<PatientResponse> findAll() {
        return patientService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a patient by id", description = "Returns 404  if the patient does not exist")
    public PatientResponse findById(@PathVariable Long id){
        return patientService.findById(id);
    }

    @PutMapping("/{id}")
    public PatientResponse update(@PathVariable Long id, @Valid @RequestBody PatientRequest request){
        return patientService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){
        patientService.delete(id);
    }
}
