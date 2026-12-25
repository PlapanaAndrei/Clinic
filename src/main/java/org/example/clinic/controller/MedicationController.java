package org.example.clinic.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.clinic.dto.MedicationRequest;
import org.example.clinic.dto.MedicationResponse;
import org.example.clinic.service.MedicationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medications")
@RequiredArgsConstructor
public class MedicationController {

    private final MedicationService medicationService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MedicationResponse create(@Valid @RequestBody MedicationRequest request){
        return medicationService.create(request);
    }

    @GetMapping
    public List<MedicationResponse> findAll(){
        return medicationService.findAll();
    }
}
