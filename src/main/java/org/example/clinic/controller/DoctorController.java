package org.example.clinic.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.clinic.dto.DoctorRequest;
import org.example.clinic.dto.DoctorResponse;
import org.example.clinic.model.Doctor;
import org.example.clinic.service.DoctorService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DoctorResponse create(@Valid @RequestBody DoctorRequest request){
        return doctorService.create(request);
    }

    @GetMapping
    public List<DoctorResponse> findAll(@RequestParam(required = false) String specialty){
        return doctorService.findAll(specialty);
    }

    @GetMapping("/{id}")
    public DoctorResponse findById(@PathVariable Long id){
        return doctorService.findById(id);
    }
}
