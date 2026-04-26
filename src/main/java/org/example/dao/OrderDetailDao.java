package org.example.dao;

import org.example.model.OrderDetail;

import java.math.BigDecimal;
import java.util.List;

public interface OrderDetailDao {
    public void save(OrderDetail orderDetail);
    public List<OrderDetail> findByOrderId(Integer orderId);
    public BigDecimal getTotalSpendingByCustomerId(Integer customerId);
}
