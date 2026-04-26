package org.example.dao.impl;

import jakarta.persistence.EntityManager;
import org.example.EntityManagerContext;
import org.example.dao.OrderDetailDao;
import org.example.model.OrderDetail;

import java.math.BigDecimal;
import java.util.List;

public class OrderDetailDaoImpl implements OrderDetailDao {
    private EntityManager em(){
        return EntityManagerContext.get();
    }

    @Override
    public void save(OrderDetail orderDetail) {
            em().persist(orderDetail);
    }
    public List<OrderDetail> findByOrderId(Integer orderId){
        return em().createQuery("SELECT od FROM OrderDetail od WHERE od.order.id = :orderId", OrderDetail.class).setParameter("orderId", orderId).getResultList();
    }

    @Override
    public BigDecimal getTotalSpendingByCustomerId(Integer customerId) {
        Double result = (Double) em().createQuery("SELECT SUM(od.unitPrice * od.quantity * (1-od.discount)) FROM OrderDetail od WHERE od.order.customer.id = :customerId").setParameter("customerId", customerId).getSingleResult();
        return result != null ? BigDecimal.valueOf(result) : BigDecimal.ZERO;
    }
}
