package com.example.Entity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    static void main() {

        try (EntityManagerFactory emf =
                     Persistence.createEntityManagerFactory("supabasePU")) {

            /*Entity Manager*/
            EntityManager em = null;

            em = emf.createEntityManager();

            em.getTransaction().begin();

            Cliente cliente = new Cliente();
            cliente.setId(1);

            em.getTransaction().commit();

        }
    }
}
