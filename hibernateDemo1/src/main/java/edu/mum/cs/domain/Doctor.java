package edu.mum.cs.domain;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private String specialtization;
    private String phone;
    private String email;
    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL)
    private List<Appointment> appointments = new ArrayList<>();



    public Doctor(String name, String specialtization, String phone, String email, List<Appointment> appointments) {
        this.name = name;
        this.specialtization = specialtization;
        this.phone = phone;
        this.email = email;
        this.appointments = appointments;

    }

    public Doctor() {

    }

    public long getId() {
        return id;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialtization() {
        return specialtization;
    }

    public void setSpecialtization(String specialtization) {
        this.specialtization = specialtization;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Appointment> getAppointments() {
        return appointments;
    }

    public void setAppointments(List<Appointment> appointments) {
        this.appointments = appointments;
    }


}

