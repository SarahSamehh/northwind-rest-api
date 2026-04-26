package org.example.service.impl;

import org.example.dao.InvoiceDao;
import org.example.dao.OrderDao;
import org.example.dao.impl.InvoiceDaoImpl;
import org.example.dao.impl.OrderDaoImpl;
import org.example.dto.InvoiceDTO;
import org.example.model.Invoice;
import org.example.model.Order;
import org.example.service.InvoiceService;
import org.example.service.OrderService;

import java.math.BigDecimal;

public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceDao invoiceDao;
    private final OrderDao orderDao;
    public final OrderService orderService;


    public InvoiceServiceImpl(){
        this.invoiceDao = new InvoiceDaoImpl();
        this.orderDao = new OrderDaoImpl();
        this.orderService = new OrderServiceImpl();
    }

    public InvoiceDTO findByOrderId(Integer orderId){
        Invoice invoice = invoiceDao.findByOrderId(orderId);
        InvoiceDTO invoiceDTO = new InvoiceDTO(invoice);
        return invoiceDTO;
    }

    public InvoiceDTO findById(Integer id){
        Invoice invoice = invoiceDao.findById(id);
        InvoiceDTO invoiceDTO = new InvoiceDTO(invoice);
        return invoiceDTO;
    }

    @Override
    public InvoiceDTO createInvoice(Integer orderId){
        Order order = orderDao.findById(orderId);
        BigDecimal total = orderService.getOrderTotal(orderId);
        Invoice invoice = new Invoice();
        invoice.setAmountDue(total);
        invoice.setOrder(order);
        invoiceDao.save(invoice);
        InvoiceDTO invoiceDTO = new InvoiceDTO(invoice);
        return invoiceDTO;
    }

}
