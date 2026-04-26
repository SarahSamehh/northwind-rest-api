package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import org.example.util.JPAUtil;

import java.io.IOException;

@WebFilter("/api/*")
public class JpaTransactionFilter implements Filter {


    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {

        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();
        if (em == null) {
            throw new IllegalStateException("No EntityManager found in the thread context");
        }
        EntityManagerContext.set(em);
        em.getTransaction().begin();
        try {
            filterChain.doFilter(servletRequest, servletResponse);
            em.getTransaction().commit();
        } catch(Exception e) {
            if(em.getTransaction().isActive())
            em.getTransaction().rollback();
            throw e;
        }
        finally{
            em.close();
            EntityManagerContext.clear();
        }
    }

}
