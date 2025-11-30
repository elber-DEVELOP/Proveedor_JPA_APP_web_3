package com.restaurante.ejb;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

/**
 * Clase utilitaria para gestionar el EntityManager de JPA
 * Utiliza el patrón Singleton para mantener una única instancia del EntityManagerFactory
 * 
 * @author Sistema de Gestión Sabor Paisa
 * @version 1.0
 */
public class JPAUtil {
    
    private static EntityManagerFactory emf;
    
    static {
        try {
            emf = Persistence.createEntityManagerFactory("SaborPaisaPU");
        } catch (Exception e) {
            System.err.println("Error al crear EntityManagerFactory: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Obtiene una nueva instancia de EntityManager
     * @return EntityManager
     */
    public static EntityManager getEntityManager() {
        if (emf == null) {
            throw new IllegalStateException("EntityManagerFactory no inicializado");
        }
        return emf.createEntityManager();
    }
    
    /**
     * Cierra el EntityManagerFactory
     */
    public static void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}
