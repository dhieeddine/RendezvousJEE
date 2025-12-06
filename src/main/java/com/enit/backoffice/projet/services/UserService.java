package com.enit.backoffice.projet.services;

import java.util.List;

import com.enit.backoffice.project.entities.User;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class UserService {

    @PersistenceContext
    private EntityManager em;

    public void ajouterUser(User user) {
        em.persist(user);
    }

    public User trouverUser(Long id) {
        return em.find(User.class, id);
    }

    public void mettreAJourUser(User user) {
        em.merge(user);
    }

    public void supprimerUser(Long id) {
        User user = em.find(User.class, id);
        if (user != null) {
            em.remove(user);
        }
    }

    public List<User> listerUsers() {
        return em.createQuery("SELECT u FROM User u", User.class).getResultList();
    }

    public User trouverParUsername(String username) {
        List<User> users = em.createQuery("SELECT u FROM User u WHERE u.username = :username", User.class)
                .setParameter("username", username)
                .getResultList();
        return users.isEmpty() ? null : users.get(0);
    }

    public User trouverParEmail(String email) {
        List<User> users = em.createQuery("SELECT u FROM User u WHERE u.email = :email", User.class)
                .setParameter("email", email)
                .getResultList();
        return users.isEmpty() ? null : users.get(0);
    }

    public List<User> trouverParRole(String role) {
        return em.createQuery("SELECT u FROM User u WHERE u.role = :role", User.class)
                .setParameter("role", role)
                .getResultList();
    }
}
