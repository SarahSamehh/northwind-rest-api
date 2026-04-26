package org.example.dao.impl;

import jakarta.persistence.EntityManager;
import org.example.EntityManagerContext;
import org.example.dao.OrderStatusDao;
import org.example.model.OrdersStatus;

public class OrderStatusDaoImpl implements OrderStatusDao {
    private EntityManager em(){
        return EntityManagerContext.get();
    }


    @Override
    public OrdersStatus findById(Byte id) {
        return em().find(OrdersStatus.class, id);
    }
}
