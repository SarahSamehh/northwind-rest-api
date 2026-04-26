package org.example.dao.impl;

import jakarta.persistence.EntityManager;
import org.example.EntityManagerContext;
import org.example.dao.OrderDao;
import org.example.model.Order;

import java.util.List;

public class OrderDaoImpl implements OrderDao {
    public EntityManager em(){
        return EntityManagerContext.get();
    }

    @Override
    public void save(Order o) {
        em().persist(o);
    }

    @Override
    public Order findById(Integer id) {
        return em().find(Order.class, id);
    }

    @Override
    public List<Order> findAllOrders() {
        List<Order> orders =  em().createQuery("SELECT o FROM Order o", Order.class).getResultList();
        return orders;
    }

    @Override
    public void delete(Integer id) {
        em().remove(findById(id));
    }

    @Override
    public List<Order> findByCustomerId(Integer customerId) {
        List<Order> orders = em().createQuery("SELECT o FROM Order o WHERE o.customer.id = :customerId", Order.class).setParameter("customerId", customerId).getResultList();
        return orders;
    }

    @Override
    public List<Order> findyShipperId(Integer shipperId) {
        return em().createQuery("SELECT o FROM Order o WHERE o.shipper.id = :shipperId", Order.class).setParameter("shipperId", shipperId).getResultList();
    }


}
