package service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class EntityManagerAdmin {
    private static final String UNIDAD_PERSISTENCE = "DEMOPG";

    public static EntityManager getEntityManager() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(UNIDAD_PERSISTENCE);
        return emf.createEntityManager();
    }

    private EntityManagerAdmin() {}
}
