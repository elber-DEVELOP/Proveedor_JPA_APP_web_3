package com.restaurante.ejb;

import com.restaurante.entity.Proveedor;
import java.util.List;
import java.util.ArrayList;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

/**
 * Facade para gestionar operaciones CRUD sobre la entidad Proveedor
 * Utiliza transacciones manuales para compatibilidad con Tomcat
 * 
 * @author Sistema de Gestión Sabor Paisa
 * @version 1.0
 */
public class ProveedorFacade {

    /**
     * Obtiene el EntityManager
     * @return EntityManager
     */
    protected EntityManager getEntityManager() {
        return JPAUtil.getEntityManager();
    }

    /**
     * Crea un nuevo proveedor en la base de datos (INSERT)
     * @param proveedor Entidad proveedor a crear
     * @throws Exception si ocurre un error al crear
     */
    public void crear(Proveedor proveedor) throws Exception {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            validarProveedor(proveedor);
            tx.begin();
            em.persist(proveedor);
            em.flush();
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw new Exception("Error al crear el proveedor: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    /**
     * Actualiza un proveedor existente en la base de datos (UPDATE)
     * @param proveedor Entidad proveedor con los datos actualizados
     * @throws Exception si ocurre un error al actualizar
     */
    public void actualizar(Proveedor proveedor) throws Exception {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            validarProveedor(proveedor);
            if (proveedor.getIdProveedor() == null) {
                throw new Exception("El ID del proveedor no puede ser nulo para actualizar");
            }
            tx.begin();
            em.merge(proveedor);
            em.flush();
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw new Exception("Error al actualizar el proveedor: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    /**
     * Elimina un proveedor de la base de datos (DELETE)
     * @param id ID del proveedor a eliminar
     * @throws Exception si ocurre un error al eliminar
     */
    public void eliminar(Integer id) throws Exception {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Proveedor proveedor = em.find(Proveedor.class, id);
            if (proveedor == null) {
                throw new Exception("No se encontró el proveedor con ID: " + id);
            }
            em.remove(proveedor);
            em.flush();
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw new Exception("Error al eliminar el proveedor: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    /**
     * Busca un proveedor por su ID (SELECT)
     * @param id ID del proveedor a buscar
     * @return Proveedor encontrado o null si no existe
     */
    public Proveedor buscarPorId(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Proveedor.class, id);
        } catch (Exception e) {
            System.err.println("Error al buscar proveedor por ID: " + e.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    /**
     * Obtiene todos los proveedores de la base de datos (SELECT ALL)
     * @return Lista de todos los proveedores
     */
    public List<Proveedor> listarTodos() {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Proveedor> query = em.createNamedQuery("Proveedor.findAll", Proveedor.class);
            return query.getResultList();
        } catch (Exception e) {
            System.err.println("Error al listar proveedores: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        } finally {
            em.close();
        }
    }

    /**
     * Busca proveedores por nombre (búsqueda parcial)
     * @param nombre Nombre o parte del nombre a buscar
     * @return Lista de proveedores que coinciden con el criterio
     */
    public List<Proveedor> buscarPorNombre(String nombre) {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Proveedor> query = em.createNamedQuery("Proveedor.findByNombre", Proveedor.class);
            query.setParameter("nombre", "%" + nombre + "%");
            return query.getResultList();
        } catch (Exception e) {
            System.err.println("Error al buscar proveedores por nombre: " + e.getMessage());
            return new ArrayList<>();
        } finally {
            em.close();
        }
    }

    /**
     * Busca un proveedor por su NIT
     * @param nit NIT del proveedor
     * @return Proveedor encontrado o null si no existe
     */
    public Proveedor buscarPorNit(String nit) {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Proveedor> query = em.createNamedQuery("Proveedor.findByNit", Proveedor.class);
            query.setParameter("nit", nit);
            List<Proveedor> resultados = query.getResultList();
            return resultados.isEmpty() ? null : resultados.get(0);
        } catch (Exception e) {
            System.err.println("Error al buscar proveedor por NIT: " + e.getMessage());
            return null;
        } finally {
            em.close();
        }
    }

    /**
     * Cuenta el total de proveedores en la base de datos
     * @return Número total de proveedores
     */
    public Long contarProveedores() {
        EntityManager em = getEntityManager();
        try {
            Query query = em.createQuery("SELECT COUNT(p) FROM Proveedor p");
            return (Long) query.getSingleResult();
        } catch (Exception e) {
            System.err.println("Error al contar proveedores: " + e.getMessage());
            return 0L;
        } finally {
            em.close();
        }
    }

    /**
     * Valida los datos de un proveedor antes de persistir
     * @param proveedor Proveedor a validar
     * @throws Exception si la validación falla
     */
    private void validarProveedor(Proveedor proveedor) throws Exception {
        if (proveedor == null) {
            throw new Exception("El proveedor no puede ser nulo");
        }
        if (proveedor.getNombre() == null || proveedor.getNombre().trim().isEmpty()) {
            throw new Exception("El nombre del proveedor es obligatorio");
        }
        if (proveedor.getNombre().length() < 3) {
            throw new Exception("El nombre del proveedor debe tener al menos 3 caracteres");
        }
        
        // Validar NIT único (solo si se proporciona)
        if (proveedor.getNit() != null && !proveedor.getNit().trim().isEmpty()) {
            Proveedor existente = buscarPorNit(proveedor.getNit());
            if (existente != null && !existente.getIdProveedor().equals(proveedor.getIdProveedor())) {
                throw new Exception("Ya existe un proveedor con el NIT: " + proveedor.getNit());
            }
        }
    }

    /**
     * Verifica si existe un proveedor con el ID especificado
     * @param id ID del proveedor
     * @return true si existe, false en caso contrario
     */
    public boolean existe(Integer id) {
        return buscarPorId(id) != null;
    }
}
