package org.example.dao.impl;

import jakarta.persistence.EntityManager;
import org.example.EntityManagerContext;
import org.example.dao.PurchaseOrderDao;
import org.example.model.PurchaseOrder;

import java.util.List;

public class PurchaseOrderImpl implements PurchaseOrderDao {
    public EntityManager em(){
        return EntityManagerContext.get();
    }

    @Override
    public PurchaseOrder findById(Integer id) {
        return em().find(PurchaseOrder.class, id);
    }

    @Override
    public List<PurchaseOrder> findAllOrders() {
        return em().createQuery("SELECT po FROM PurchaseOrder po", PurchaseOrder.class).getResultList();
    }

    @Override
    public List<PurchaseOrder> findBySupplierId(Integer supplierId) {
        return em().createQuery("SELECT po FROM PurchaseOrder po WHERE po.supplier.id = :supplierId", PurchaseOrder.class).setParameter("supplierId", supplierId).getResultList();
    }
}
