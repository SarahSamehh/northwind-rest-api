package org.example.service;

import org.example.dto.InvoiceDTO;
import org.example.model.Invoice;

public interface InvoiceService {
    public InvoiceDTO findByOrderId(Integer orderId);
    public InvoiceDTO findById(Integer id);
    public InvoiceDTO createInvoice(Integer orderId);
}
