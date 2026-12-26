package org.example.clinic.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.clinic.dto.PrescriptionRequest;
import org.example.clinic.dto.PrescriptionResponse;
import org.example.clinic.service.PrescriptionService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prescriptions")
@RequiredArgsConstructor
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PrescriptionResponse create(@Valid @RequestBody PrescriptionRequest request){
        return prescriptionService.create(request);
    }

    @GetMapping("/{id}")
    public PrescriptionResponse findById(@PathVariable Long id){
        return prescriptionService.findByd(id);
    }

    @GetMapping
    public List<PrescriptionResponse> findByPatient(@RequestParam Long patientId){
        return prescriptionService.findByPatient(patientId);
    }
}
