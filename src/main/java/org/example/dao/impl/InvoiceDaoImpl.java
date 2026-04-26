package org.example.dao.impl;

import jakarta.persistence.EntityManager;
import org.example.EntityManagerContext;
import org.example.dao.InvoiceDao;
import org.example.model.Invoice;
import org.example.model.OrderDetail;

import java.math.BigDecimal;
import java.util.List;

public class InvoiceDaoImpl implements InvoiceDao {

    private EntityManager em(){
        return EntityManagerContext.get();
    }

    @Override
    public void createInvoice(Invoice invoice, List<OrderDetail> orderDetailList) {

        if (orderDetailList == null || orderDetailList.isEmpty()) {
            throw new IllegalArgumentException("Order details cannot be empty");
        }

        BigDecimal total = BigDecimal.ZERO;

        for(OrderDetail od:orderDetailList){
            total = total.add(od.getUnitPrice().multiply(od.getQuantity()));
        }
        invoice.setAmountDue(total);
        invoice.setOrder(orderDetailList.get(0).getOrder());
        em().persist(invoice);
    }

    @Override
    public Invoice findById(Integer id) {
        Invoice invoice = em().find(Invoice.class, id);
        return invoice;
    }

    public Invoice findByOrderId(Integer orderId){
        return em().createQuery("SELECT i FROM Invoice i WHERE i.order.id = :orderId", Invoice.class).setParameter("orderId", orderId).getSingleResult();
    }

    @Override
    public void save(Invoice invoice) {
        em().persist(invoice);
    }

}
