package com.enit.backoffice.projet.services;

import java.time.LocalDateTime;
import java.util.List;

import com.enit.backoffice.project.entities.Appointment;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class AppointmentService {

    @PersistenceContext
    private EntityManager em;

    public void ajouterAppointment(Appointment appointment) {
        em.persist(appointment);
    }

    public Appointment trouverAppointment(Long id) {
        return em.find(Appointment.class, id);
    }

    public void mettreAJourAppointment(Appointment appointment) {
        em.merge(appointment);
    }

    public void supprimerAppointment(Long id) {
        Appointment appointment = em.find(Appointment.class, id);
        if (appointment != null) {
            em.remove(appointment);
        }
    }

    public List<Appointment> listerAppointments() {
        return em.createQuery("SELECT a FROM Appointment a", Appointment.class).getResultList();
    }

    public List<Appointment> trouverParPatient(Long patientId) {
        return em.createQuery("SELECT a FROM Appointment a WHERE a.patient.id = :patientId", Appointment.class)
                .setParameter("patientId", patientId)
                .getResultList();
    }

    public List<Appointment> trouverParDoctor(Long doctorId) {
        return em.createQuery("SELECT a FROM Appointment a WHERE a.doctor.id = :doctorId", Appointment.class)
                .setParameter("doctorId", doctorId)
                .getResultList();
    }

    public List<Appointment> trouverParDate(LocalDateTime date) {
        return em.createQuery("SELECT a FROM Appointment a WHERE a.appointmentDate = :date", Appointment.class)
                .setParameter("date", date)
                .getResultList();
    }

    public List<Appointment> trouverParStatut(String statut) {
        return em.createQuery("SELECT a FROM Appointment a WHERE a.status = :status", Appointment.class)
                .setParameter("status", statut)
                .getResultList();
    }
}
