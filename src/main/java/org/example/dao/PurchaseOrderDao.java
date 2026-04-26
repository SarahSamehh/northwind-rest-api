package org.example.dao;

import org.example.model.PurchaseOrder;

import java.util.List;

public interface PurchaseOrderDao {
    public PurchaseOrder findById(Integer id);
    public List<PurchaseOrder> findAllOrders();
    public List<PurchaseOrder> findBySupplierId(Integer supplierId);
}
