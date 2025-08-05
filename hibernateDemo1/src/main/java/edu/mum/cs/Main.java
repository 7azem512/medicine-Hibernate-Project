package edu.mum.cs;

import edu.mum.cs.domain.*;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory factory = Persistence.createEntityManagerFactory("edu.mum.cs");
        EntityManager em = factory.createEntityManager();

        em.getTransaction().begin();

        // Create Doctors
        Doctor doctor1 = new Doctor("Dr. Hazem Saed", "Cardiology", "01099738854", "hazemsaed@gmail.com", new ArrayList<>());
        Doctor doctor2 = new Doctor("Dr. Mona Ali", "Dermatology", "01111222333", "mona@example.com", new ArrayList<>());

        // Create Patients
        patient patient1 = new patient("Omar", 21, "Male", "01278485228", "omar@gmail.com", new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
        patient patient2 = new patient("Sara", 25, "Female", "01098765432", "sara@gmail.com", new ArrayList<>(), new ArrayList<>(), new ArrayList<>());

        // Create Appointments
        Appointment appointment1 = new Appointment();
        appointment1.setDoctor(doctor1);
        appointment1.setPatient(patient1);

        Appointment appointment2 = new Appointment();
        appointment2.setDoctor(doctor2);
        appointment2.setPatient(patient2);

        // Add appointments to Doctor & Patient
        doctor1.getAppointments().add(appointment1);
        doctor2.getAppointments().add(appointment2);

        patient1.getAppointment().add(appointment1);
        patient2.getAppointment().add(appointment2);

        // Create Medical Records
        MedicalRecord record1 = new MedicalRecord();
        record1.setPatient(patient1);

        MedicalRecord record2 = new MedicalRecord();
        record2.setPatient(patient2);

        // Create Prescriptions
        Prescription prescription1 = new Prescription();
        prescription1.setPatient(patient1);

        Prescription prescription2 = new Prescription();
        prescription2.setPatient(patient2);

        // Add records and prescriptions to patients
        patient1.getMedicalRecords().add(record1);
        patient1.getPrescription().add(prescription1);

        patient2.getMedicalRecords().add(record2);
        patient2.getPrescription().add(prescription2);

        // Persist everything
        em.persist(doctor1);
        em.persist(doctor2);

        em.persist(patient1);
        em.persist(patient2);

        em.persist(appointment1);
        em.persist(appointment2);

        em.persist(record1);
        em.persist(record2);

        em.persist(prescription1);
        em.persist(prescription2);

        em.getTransaction().commit();
        em.close();
        factory.close();
    }
}
