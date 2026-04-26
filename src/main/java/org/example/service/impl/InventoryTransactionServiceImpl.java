package org.example.service.impl;

import org.example.dao.InventoryTransactionDao;
import org.example.dao.impl.InventoryTransactionDaoImpl;
import org.example.dto.InventoryTransactionDTO;
import org.example.model.InventoryTransaction;
import org.example.service.InventoryTransactionService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class InventoryTransactionServiceImpl implements InventoryTransactionService {
    private final InventoryTransactionDao inventoryTransactionDao;
    public InventoryTransactionServiceImpl(){
        inventoryTransactionDao = new InventoryTransactionDaoImpl();
    }

    @Override
    public List<InventoryTransactionDTO> findByProductId(Integer productId) {
        List<InventoryTransaction> inventoryTransaction = inventoryTransactionDao.findByProductId(productId);
        List<InventoryTransactionDTO> inventoryTransactionDTOs = new ArrayList<>();
        for(InventoryTransaction it : inventoryTransaction){
            inventoryTransactionDTOs.add(new InventoryTransactionDTO(it));
        }
        return inventoryTransactionDTOs;
    }

    @Override
    public List<InventoryTransactionDTO> findByOrderId(Integer orderId) {
        List<InventoryTransaction> inventoryTransaction = inventoryTransactionDao.findByOrderId(orderId);
        List<InventoryTransactionDTO> inventoryTransactionDTOs = new ArrayList<>();
        for(InventoryTransaction it : inventoryTransaction){
            inventoryTransactionDTOs.add(new InventoryTransactionDTO(it));
        }
        return inventoryTransactionDTOs;
    }

    @Override
    public BigDecimal getTotalReceivedForProduct(Integer productId) {
        return inventoryTransactionDao.getTotalReceivedForProduct(productId);
    }


}
