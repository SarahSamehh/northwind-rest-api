package org.example.service;

import org.example.dto.InventoryTransactionDTO;

import java.math.BigDecimal;
import java.util.List;

public interface InventoryTransactionService {
    public List<InventoryTransactionDTO> findByProductId(Integer productId);
    public List<InventoryTransactionDTO> findByOrderId(Integer orderId);
    public BigDecimal getTotalReceivedForProduct(Integer productId);
}
