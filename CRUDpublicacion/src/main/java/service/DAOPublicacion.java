// src/main/java/service/DAOPublicacion.java
package service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import model.Publicacion;
import org.hibernate.QueryException;

import java.util.List;

public class DAOPublicacion implements IDAOPublicacion{

    public List<Publicacion> getAll() {
        EntityManager em = EntityManagerAdmin.getEntityManager();
        try {
            TypedQuery<Publicacion> query = em.createNamedQuery("Publicacion.findAll", Publicacion.class);
            return query.getResultList();
        } catch (QueryException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (em != null && em.isOpen()) em.close();
        }
        return null;
    }

    public void insert(Publicacion publicacion) {
        EntityManager em = EntityManagerAdmin.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(publicacion);
            em.flush();
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em != null && em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            if (em != null && em.isOpen()) em.close();
        }
    }

    public void update(Publicacion publicacion) {
        EntityManager em = EntityManagerAdmin.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(publicacion);
            em.flush();
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em != null && em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            if (em != null && em.isOpen()) em.close();
        }
    }

    public void delete(Publicacion publicacion) {
        EntityManager em = EntityManagerAdmin.getEntityManager();
        try {
            em.getTransaction().begin();
            Publicacion managed = em.contains(publicacion) ? publicacion : em.merge(publicacion);
            em.remove(managed);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em != null && em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            if (em != null && em.isOpen()) em.close();
        }
    }

    public Publicacion findById(Long id) {
        EntityManager em = EntityManagerAdmin.getEntityManager();
        try {
            return em.find(Publicacion.class, id);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (em != null && em.isOpen()) em.close();
        }
        return null;
    }
}
