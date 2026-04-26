package org.example.dao.impl;

import jakarta.persistence.EntityManager;
import org.example.EntityManagerContext;
import org.example.dao.InventoryTransactionDao;
import org.example.model.InventoryTransaction;

import java.math.BigDecimal;
import java.util.List;

public class InventoryTransactionDaoImpl implements InventoryTransactionDao {

    private EntityManager em(){
        return EntityManagerContext.get();
    }

    @Override
    public void save(InventoryTransaction inventoryTransaction) {
        em().persist(inventoryTransaction);
    }

    @Override
    public List<InventoryTransaction> findByProductId(Integer productId) {
        return em().createQuery("SELECT it FROM InventoryTransaction it WHERE it.product.id = :productId", InventoryTransaction.class).setParameter("productId", productId).getResultList();
    }

    @Override
    public List<InventoryTransaction> findByOrderId(Integer orderId) {
        return em().createQuery("SELECT it FROM InventoryTransaction it WHERE it.customerOrder.id = :orderId", InventoryTransaction.class).setParameter("orderId", orderId).getResultList();
    }

    @Override
    public BigDecimal getTotalReceivedForProduct(Integer productId) {
        return em().createQuery("SELECT COALESCE( SUM(it.quantity),0.0) FROM InventoryTransaction it WHERE it.product.id = :productId AND it.transactionType.typeName='Purchased'", BigDecimal.class).setParameter("productId", productId).getSingleResult();
    }

    @Override
    public BigDecimal computeStockforProduct(Integer productId) {
        return em().createQuery("SELECT COALESCE(SUM(CASE  WHEN it.transactionType.typeName='Purchased' THEN it.quantity ELSE -it.quantity END),0.0) FROM InventoryTransaction it WHERE it.product.id = :productId", BigDecimal.class).setParameter("productId", productId).getSingleResult();
    }

    public void decrementStock(Integer productId, BigDecimal quantity){
        em().createQuery("UPDATE InventoryTransaction it SET it.quantity = it.quantity - :quantity WHERE it.product.id = :productId AND it.transactionType.typeName='Purchased'").setParameter("productId", productId).setParameter("quantity", quantity).executeUpdate();
    }
}
