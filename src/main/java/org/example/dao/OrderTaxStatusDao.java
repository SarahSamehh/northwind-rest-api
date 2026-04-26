package org.example.dao;
import org.example.model.OrdersTaxStatus;

public interface OrderTaxStatusDao {
    public OrdersTaxStatus findById(Byte id);
}
