package org.example.dao;
import org.example.model.Invoice;
import org.example.model.OrderDetail;

import java.util.List;

public interface InvoiceDao {
    public void createInvoice(Invoice invoice, List<OrderDetail> orderDetailList);
    public Invoice findById(Integer id);
    public Invoice findByOrderId(Integer orderId);
    public void save(Invoice invoice);

}
