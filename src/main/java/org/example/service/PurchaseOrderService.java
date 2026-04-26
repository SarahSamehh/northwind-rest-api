package org.example.service;

import org.example.dto.PurchaseOrderDTO;
import org.example.model.PurchaseOrder;

import java.util.List;

public interface PurchaseOrderService{
    public PurchaseOrderDTO findById(Integer id);
    public List<PurchaseOrderDTO> findAllOrders();
    public List<PurchaseOrderDTO> findBySupplierId(Integer supplierId);
}
