
package com.mycompany.tallermecanico.persistencia;

import com.mycompany.tallermecanico.logica.OrdenServicio;
import com.mycompany.tallermecanico.persistencia.exceptions.NonexistentEntityException;
import java.io.Serializable;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Query;
import javax.persistence.EntityNotFoundException;
import javax.persistence.Persistence;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;


public class OrdenServicioJpaController implements Serializable {

    public OrdenServicioJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;
    
     public OrdenServicioJpaController() {
        emf=Persistence.createEntityManagerFactory("TallerMecanicoPU");
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(OrdenServicio ordenServicio) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(ordenServicio);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(OrdenServicio ordenServicio) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            ordenServicio = em.merge(ordenServicio);
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                int id = ordenServicio.getIdOrden();
                if (findOrdenServicio(id) == null) {
                    throw new NonexistentEntityException("The ordenServicio with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(int id) throws NonexistentEntityException {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            OrdenServicio ordenServicio;
            try {
                ordenServicio = em.getReference(OrdenServicio.class, id);
                ordenServicio.getIdOrden();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The ordenServicio with id " + id + " no longer exists.", enfe);
            }
            em.remove(ordenServicio);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<OrdenServicio> findOrdenServicioEntities() {
        return findOrdenServicioEntities(true, -1, -1);
    }

    public List<OrdenServicio> findOrdenServicioEntities(int maxResults, int firstResult) {
        return findOrdenServicioEntities(false, maxResults, firstResult);
    }

    private List<OrdenServicio> findOrdenServicioEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(OrdenServicio.class));
            Query q = em.createQuery(cq);
            if (!all) {
                q.setMaxResults(maxResults);
                q.setFirstResult(firstResult);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public OrdenServicio findOrdenServicio(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(OrdenServicio.class, id);
        } finally {
            em.close();
        }
    }

    public int getOrdenServicioCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<OrdenServicio> rt = cq.from(OrdenServicio.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
