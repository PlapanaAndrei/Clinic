package org.example.clinic.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.clinic.dto.AppointmentRequest;
import org.example.clinic.dto.AppointmentResponse;
import org.example.clinic.service.AppointmentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AppointmentResponse create(@Valid @RequestBody AppointmentRequest request){
        return appointmentService.create(request);
    }

    @GetMapping("/{id}")
    public AppointmentResponse findById(@PathVariable Long id){
        return appointmentService.findById(id);
    }

    @GetMapping
    public List<AppointmentResponse> findByPatient(@RequestParam Long patientId){
        return appointmentService.findByPatient(patientId);
    }

    @PatchMapping("/{id}/cancel")
    public AppointmentResponse cancel(@PathVariable Long id){
        return appointmentService.cancel(id);
    }

    @PatchMapping("/{id}/complete")
    public AppointmentResponse complete(@PathVariable Long id){
        return appointmentService.complete(id);
    }
}
