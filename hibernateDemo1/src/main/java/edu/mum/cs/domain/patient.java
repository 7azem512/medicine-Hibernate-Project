package edu.mum.cs.domain;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class patient {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private int age;
    private String gender;
    private String phone;
    private String email;
    @OneToMany(mappedBy = "patient" , cascade = CascadeType.ALL)
    private List<Appointment> appointment=new ArrayList<Appointment>();
    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
    private List<MedicalRecord> medicalRecords = new ArrayList<>();
    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
    List<Prescription>  prescriptions = new ArrayList<>();
    public patient(String name, int age, String gender, String phone, String email, List<Appointment> appointment, List<MedicalRecord> medicalRecords , List<Prescription> prescriptions) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.phone = phone;
        this.email = email;
        this.appointment = appointment;
        this.medicalRecords = medicalRecords;
        this.prescriptions = prescriptions;}
    public patient() {}
    public long getId() {return id;}
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public int getAge() {return age;}
    public void setAge(int age) {this.age = age;}
    public String getGender() {return gender;}
    public void setGender(String gender) {this.gender = gender;}
    public String getPhone() {return phone;}
    public void setPhone(String phone) {this.phone = phone;}
    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}
    public List<Appointment> getAppointment() {return appointment;}
    public void setAppointment(List<Appointment> appointment) {this.appointment = appointment;}
    public List<Prescription> getPrescription() {return prescriptions;}
    public void setPrescription(List<Prescription> prescriptions) {this.prescriptions = prescriptions;}
    public List<MedicalRecord> getMedicalRecords() {return medicalRecords;}
    public void setMedicalRecords(List<MedicalRecord> medicalRecords) {this.medicalRecords = medicalRecords;}

}
