package es.simonsg.tiendadb.model.util;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class JPAUtil {
    private static JPAUtil instance;
    private EntityManagerFactory emf;

    private JPAUtil() {
        try {
            emf = Persistence.createEntityManagerFactory("tiendadb");
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al crear el EntityManagerFactory ", e);
        }
    }
    public static JPAUtil getInstance() {
        if (instance == null) {
            synchronized (JPAUtil.class) {
                if (instance == null) {
                    instance = new JPAUtil();
                }
            }
        }
        return instance;
    }
    public EntityManagerFactory getEntityManagerFactory() {
        return emf;
    }

    public void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}
