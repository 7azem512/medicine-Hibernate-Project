package edu.mum.cs.domain;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
public class MedicalRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String diagnosis;
    private String treatment;
    private LocalDate date;
    @ManyToOne
    private patient patient;

    public MedicalRecord(String diagnosis, String treatment, LocalDate date, patient patient) {
        this.diagnosis = diagnosis;
        this.treatment = treatment;
        this.date = date;
        this.patient = patient;
    }
    public MedicalRecord() {}
    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    public String getDiagnosis() {return diagnosis;}
    public void setDiagnosis(String diagnosis) {this.diagnosis = diagnosis;}
    public String getTreatment() {return treatment;}
    public void setTreatment(String treatment) {this.treatment = treatment;}
    public LocalDate getDate() {return date;}
    public void setDate(LocalDate date) {this.date = date;}
    public patient getPatient() {return patient;}
    public void setPatient(patient patient) {this.patient = patient;}


}
