package org.example.clinic.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "prescriptions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "appointment_id", nullable = false, unique = true)
    private Appointment appointment;

    @Column(nullable = false)
    private LocalDateTime issuedAt;

    private String notes;

    @ManyToMany
    @JoinTable(name = "presctiption_medications",
                joinColumns = @JoinColumn(name = "prescription_id"),
                inverseJoinColumns = @JoinColumn(name = "medication_id"))
    @Builder.Default
    private Set<Medication> medications = new HashSet<>();
}
