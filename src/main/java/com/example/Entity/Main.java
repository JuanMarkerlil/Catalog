package com.example.Entity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {

        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("supabasePU")) {

            EntityManager em = emf.createEntityManager();

            em.getTransaction().begin();

            usuario us1 = new usuario();

            us1.setNombre("juan");
            us1.setId(12);
            us1.setEdad(12);
            em.persist(us1);

            em.getTransaction().commit();

            em.close();
        }
    }
}