package org.example.dao;

import org.example.model.OrdersStatus;

public interface OrderStatusDao {
    public OrdersStatus findById(Byte id);
}
