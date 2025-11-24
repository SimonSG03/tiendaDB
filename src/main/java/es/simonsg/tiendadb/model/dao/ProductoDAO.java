package es.simonsg.tiendadb.model.dao;

import es.simonsg.tiendadb.model.entity.Producto;
import es.simonsg.tiendadb.model.util.JPAUtil;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import javax.persistence.EntityTransaction;
import java.util.List;

public class ProductoDAO {

    //CRUD basico con EntityManager
    //CREATE - Persist
    public boolean persist(Producto producto) {
        EntityManager em = JPAUtil.getInstance().getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = null;
        try {
            tx = em.getTransaction();
            tx.begin();
            em.persist(producto);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
            return false;
        } finally {
            em.close();
        }
    }

    // READ - Find
    public Producto find(int id) {
        EntityManager em = JPAUtil.getInstance().getEntityManagerFactory().createEntityManager();
        try {
            return em.find(Producto.class, id);
        } finally {
            em.close();
        }
    }

    // UPDATE - Merge
    public boolean merge(Producto producto) {
        EntityManager em = JPAUtil.getInstance().getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = null;
        try {
            tx = em.getTransaction();
            tx.begin();
            em.merge(producto);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
            return false;
        } finally {
            em.close();
        }
    }

    // DELETE - Remove
    public boolean delete(int id) {
        EntityManager em = JPAUtil.getInstance().getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = null;
        try {
            tx = em.getTransaction();
            tx.begin();
            Producto p = em.find(Producto.class, id);
            if (p != null) {
                em.remove(p);
                tx.commit();
                return true;
            }
            return false;
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
            return false;
        } finally {
            em.close();
        }
    }

    // Query 1: Listar todos (JPQL)
    public List<Producto> listarTodos() {
        EntityManager em = JPAUtil.getInstance().getEntityManagerFactory().createEntityManager();
        try {
            TypedQuery<Producto> query = em.createQuery(
                    "SELECT p FROM Producto p ORDER BY p.id",
                    Producto.class
            );
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    // Query 2: Buscar por nombre (JPQL)
    public List<Producto> buscarPorNombre(String nombre) {
        EntityManager em = JPAUtil.getInstance().getEntityManagerFactory().createEntityManager();
        try {
            TypedQuery<Producto> query = em.createQuery(
                    "SELECT p FROM Producto p WHERE LOWER(p.nombre) LIKE LOWER(:nombre)",
                    Producto.class
            );
            query.setParameter("nombre", "%" + nombre + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    // Query 3: Productos con stock bajo (JPQL)
    public List<Producto> stockBajo (int umbral) {
        EntityManager em = JPAUtil.getInstance().getEntityManagerFactory().createEntityManager();
        try {
            TypedQuery<Producto> query = em.createQuery(
                    "SELECT p FROM Producto p WHERE p.stock <= :umbral ORDER BY p.stock", Producto.class
            );
            query.setParameter("umbral", umbral);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}
