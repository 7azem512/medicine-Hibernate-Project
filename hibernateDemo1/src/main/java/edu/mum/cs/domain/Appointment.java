package edu.mum.cs.domain;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private LocalDateTime appointmentDate;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private patient patient;
    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;
    private String notes;

    @OneToMany(mappedBy = "appointment", cascade = CascadeType.ALL)
    private List<Prescription> prescriptions = new ArrayList<>();


    public Appointment(LocalDateTime appointmentDate, patient patient, Doctor doctor, String notes, List<Prescription> prescriptions) {
        this.appointmentDate = appointmentDate;
        this.patient = patient;
        this.doctor = doctor;
        this.notes = notes;
        this.prescriptions = prescriptions;
    }
    public Appointment(){}

    public long getId() {return id;}
    public LocalDateTime getAppointmentDate() {return appointmentDate;}
    public void setAppointmentDate(LocalDateTime appointmentDate) {this.appointmentDate = appointmentDate;}
    public patient getPatient() {return patient;}
    public void setPatient(patient patient) {this.patient = patient;}
    public Doctor getDoctor() {return doctor;}
    public void setDoctor(Doctor doctor) {this.doctor = doctor;}
    public String getNotes() {return notes;}
    public void setNotes(String notes) {this.notes = notes;}
    public List<Prescription> getPrescriptions() {return prescriptions;}
    public void setPrescriptions(List<Prescription> prescriptions) {this.prescriptions = prescriptions;}
}
