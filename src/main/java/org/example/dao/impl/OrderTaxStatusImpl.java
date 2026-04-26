package org.example.dao.impl;

import jakarta.persistence.EntityManager;
import org.example.EntityManagerContext;
import org.example.dao.OrderTaxStatusDao;
import org.example.model.OrdersTaxStatus;

public class OrderTaxStatusImpl implements OrderTaxStatusDao {
    private EntityManager em(){
        return EntityManagerContext.get();
    }

    @Override
    public OrdersTaxStatus findById(Byte id) {
        return em().find(OrdersTaxStatus.class, id);
    }

}
