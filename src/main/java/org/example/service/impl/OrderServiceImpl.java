package org.example.service.impl;

import org.example.dao.*;
import org.example.dao.impl.*;
import org.example.dto.OrderDTO;
import org.example.model.*;
import org.example.service.OrderService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


public class OrderServiceImpl implements OrderService {
    private final OrderDao orderDao;
    private final CustomerDao customerDao;
    private final OrderDetailDao orderDetailDao;
    private final InventoryTransactionDao inventoryTransactionDao;
    private final ShipperDao shipperDao;
    private final OrderTaxStatusDao orderTaxStatusDao;
    private final OrderStatusDao orderStatusDao;

    public OrderServiceImpl() {
        this.orderDao =  new OrderDaoImpl();
        this.customerDao = new CustomerDaoImpl();
        this.orderDetailDao = new OrderDetailDaoImpl();
        this.inventoryTransactionDao = new InventoryTransactionDaoImpl();
        this.shipperDao = new ShipperDaoImpl();
        this.orderTaxStatusDao = new OrderTaxStatusImpl();
        this.orderStatusDao = new OrderStatusDaoImpl();
    }

    public void update(Integer id, OrderDTO o) {

        Order order = orderDao.findById(id);
        if(order == null){
            throw new RuntimeException("Order not found");
        }
        if (o.getCustomerId() != null) {
            Customer customer = customerDao.findById(o.getCustomerId());
            order.setCustomer(customer);
        }

        if (o.getShipperId() != null) {
            Shipper shipper = shipperDao.findById(o.getShipperId());
            order.setShipper(shipper);
        }

        if (o.getTaxStatusId() != null) {
            OrdersTaxStatus taxStatus = orderTaxStatusDao.findById(o.getTaxStatusId());
            order.setTaxStatus(taxStatus);
        }

        if (o.getStatusId() != null) {
            OrdersStatus status = orderStatusDao.findById(o.getStatusId());
            order.setStatus(status);
        }

//        order.setOrderDate(o.getOrderDate());
//        order.setShippedDate(o.getShippedDate());
//        order.setPaidDate(o.getPaidDate());

        order.setShipName(o.getShipName());
        order.setShipAddress(o.getShipAddress());
        order.setShipCity(o.getShipCity());
        order.setShipStateProvince(o.getShipStateProvince());
        order.setShipZipPostalCode(o.getShipZipPostalCode());
        order.setShipCountryRegion(o.getShipCountryRegion());

        order.setShippingFee(o.getShippingFee());
        order.setTaxes(o.getTaxes());
        order.setTaxRate(o.getTaxRate());

        order.setPaymentType(o.getPaymentType());
        order.setNotes(o.getNotes());
        orderDao.save(order);
    }

    public OrderDTO findById(Integer id) {
        Order order = orderDao.findById(id);
        OrderDTO orderDTO = new OrderDTO(order);
        return orderDTO;
    }

    public void delete(Integer id) {
        orderDao.delete(id);
    }

    public List<OrderDTO> findAllOrders() {
        List<Order> orderList = orderDao.findAllOrders();
        List<OrderDTO> orderDTOList = new ArrayList<>();
        for(Order order:orderList){
            orderDTOList.add(new OrderDTO(order));
        }
        return orderDTOList;
    }

    @Override
    public void createOrder(Integer customerId, List<OrderDetail> orderDetail) {
        Order order = new Order();
        Customer customer = customerDao.findById(customerId);
        order.setCustomer(customer);


        orderDao.save(order);

        for(OrderDetail od:orderDetail){
            BigDecimal stock= inventoryTransactionDao.computeStockforProduct(od.getProduct().getId());
            if(stock.compareTo(od.getQuantity()) >= 0) {
                inventoryTransactionDao.decrementStock(od.getProduct().getId(), od.getQuantity());
                od.setOrder(order);
            }
            orderDetailDao.save(od);
        }
    }

    public BigDecimal getOrderTotal(Integer orderId) {
        List<OrderDetail> orderDetailList = orderDetailDao.findByOrderId(orderId);
        BigDecimal total = BigDecimal.ZERO;
        for(OrderDetail od:orderDetailList){
            total = total.add(od.getUnitPrice().multiply(od.getQuantity()).multiply(BigDecimal.valueOf(1-od.getDiscount())));
        }
        return total;
    }

    @Override
    public List<OrderDTO> getOrderByCustomerId(Integer customerId) {
        List<Order> orderList = orderDao.findByCustomerId(customerId);
        List<OrderDTO> orderDTOList = new ArrayList<>();
        for(Order order:orderList){
            orderDTOList.add(new OrderDTO(order));
        }
        return orderDTOList;
    }



    @Override
    public List<OrderDTO> findByShipperId(Integer shipperId) {
        List<Order> orderList = orderDao.findyShipperId(shipperId);
        List<OrderDTO> orderDTOList = new ArrayList<>();
        for(Order order:orderList){
            orderDTOList.add(new OrderDTO(order));
        }
        return orderDTOList;
    }


}
