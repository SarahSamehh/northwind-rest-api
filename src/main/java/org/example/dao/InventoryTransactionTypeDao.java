package org.example.dao;

import org.example.model.InventoryTransactionType;

public interface InventoryTransactionTypeDao {
    public InventoryTransactionType findByName(String name);

}
