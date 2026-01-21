package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Application {

    public static void main(String[] args) {
        EntityManagerFactory emf = null;
        EntityManager em = null;

        try {
            System.out.println("Tentativo di connessione al database u4d13...");

            emf = Persistence.createEntityManagerFactory("u4d13pu");
            em = emf.createEntityManager();

            System.out.println("Connessione al database u4d13 stabilita con successo!");

        } catch (Exception e) {
            System.err.println("Errore durante la connessione al database:");
            e.printStackTrace();
        } finally {
            if (em != null) {
                em.close();
            }
            if (emf != null) {
                emf.close();
            }
            System.out.println("Risorse chiuse.");
        }
    }
}
