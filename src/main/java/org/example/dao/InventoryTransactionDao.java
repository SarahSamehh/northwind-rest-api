package org.example.dao;

import org.example.model.InventoryTransaction;

import java.math.BigDecimal;
import java.util.List;

public interface InventoryTransactionDao {
    public void save(InventoryTransaction inventoryTransaction);
    public List<InventoryTransaction> findByProductId(Integer productId);
    public List<InventoryTransaction> findByOrderId(Integer orderId);
    public BigDecimal getTotalReceivedForProduct(Integer productId);
    public BigDecimal computeStockforProduct(Integer productId);
    public void decrementStock(Integer productId, BigDecimal quantity);
}
