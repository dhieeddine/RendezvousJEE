package com.enit.backoffice.projet.services;

import java.util.List;

import com.enit.backoffice.project.entities.Doctor;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class DoctorService {

    @PersistenceContext
    private EntityManager em;

    public void ajouterDoctor(Doctor doctor) {
        em.persist(doctor);
    }

    public Doctor trouverDoctor(Long id) {
        return em.find(Doctor.class, id);
    }

    public void mettreAJourDoctor(Doctor doctor) {
        em.merge(doctor);
    }

    public void supprimerDoctor(Long id) {
        Doctor doctor = em.find(Doctor.class, id);
        if (doctor != null) {
            em.remove(doctor);
        }
    }

    public List<Doctor> listerDoctors() {
        return em.createQuery("SELECT d FROM Doctor d", Doctor.class).getResultList();
    }

    public List<Doctor> trouverParSpecialisation(String specialisation) {
        return em.createQuery("SELECT d FROM Doctor d WHERE d.specialization = :spec", Doctor.class)
                .setParameter("spec", specialisation)
                .getResultList();
    }
}
