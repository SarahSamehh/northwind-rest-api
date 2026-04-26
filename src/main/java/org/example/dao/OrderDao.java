package org.example.dao;
import org.example.model.Order;

import java.util.List;

public interface OrderDao {
    public void save(Order o);
    public Order findById(Integer id);
    public List<Order> findAllOrders();
    public void delete(Integer id);
    public List<Order> findByCustomerId(Integer customerId);
    public List<Order> findyShipperId(Integer shipperId);
   // public BigDecimal getOrderTotal(Integer orderId);
}
