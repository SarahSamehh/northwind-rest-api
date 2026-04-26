package org.example.service;

import org.example.dto.OrderDTO;
import org.example.model.Order;
import org.example.model.OrderDetail;

import java.math.BigDecimal;
import java.util.List;

public interface OrderService {
    public void createOrder(Integer customerId, List<OrderDetail> orderDetail);
    public List<OrderDTO> getOrderByCustomerId(Integer customerId);
    public List<OrderDTO> findByShipperId(Integer shipperId);
    public BigDecimal getOrderTotal(Integer orderId) ;
    public void update(Integer id, OrderDTO o);
    public List<OrderDTO> findAllOrders();
    public void delete(Integer orderId);
    public OrderDTO findById(Integer orderId);


    }
