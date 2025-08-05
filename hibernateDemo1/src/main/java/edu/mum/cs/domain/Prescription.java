package edu.mum.cs.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Prescription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String medicine;
    private String dosage;
    private String instruction;
    private LocalDate datePrescribed ;



    @ManyToOne
    @JoinColumn(name = "patient_id")
    private patient patient;

    @ManyToOne
    @JoinColumn(name = "appointment_id")
    private Appointment appointment;




}
