package org.example.dao.impl;

import jakarta.persistence.EntityManager;
import org.example.EntityManagerContext;
import org.example.dao.InventoryTransactionTypeDao;
import org.example.model.InventoryTransactionType;

public class InventoryTransactionTypeDaoImpl implements InventoryTransactionTypeDao {
    private EntityManager em(){
        return EntityManagerContext.get();
    }


    @Override
    public InventoryTransactionType findByName(String name) {
        return em().createQuery("SELECT it FROM InventoryTransactionType it WHERE it.typeName = :typeName", InventoryTransactionType.class).setParameter("typeName", name).getSingleResult();
    }
}
