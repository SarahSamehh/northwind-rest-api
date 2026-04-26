package org.example.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {

        private static final EntityManagerFactory emf;

        static {
            emf = Persistence.createEntityManagerFactory("ecommerceNW");
        }

        public static EntityManagerFactory getEntityManagerFactory() {
            return emf;
        }

        public static void close() {
            if (emf != null && emf.isOpen()) {
                emf.close();
            }
        }

}
