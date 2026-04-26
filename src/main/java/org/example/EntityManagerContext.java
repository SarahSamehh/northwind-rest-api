package org.example;

import jakarta.persistence.EntityManager;

public class EntityManagerContext {
    private static final ThreadLocal<EntityManager> CONTEXT = new ThreadLocal<>();

    public static void set(EntityManager em)  { CONTEXT.set(em); }
    public static EntityManager get()         { return CONTEXT.get(); }
    public static void clear()                { CONTEXT.remove(); }
}
