package org.example.controller;


import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.example.dto.InvoiceDTO;
import org.example.service.InvoiceService;
import org.example.service.impl.InvoiceServiceImpl;

@Path("/invoices")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class InvoiceController {
    public final InvoiceService invoiceService;

    public InvoiceController() {
        this.invoiceService = new InvoiceServiceImpl();
    }

    @GET
    @Path("orders/{orderId}")
    public InvoiceDTO findByOrderId(@PathParam("orderId") Integer orderId){
        return invoiceService.findByOrderId(orderId);
    }

    @GET
    @Path("/{id}")
    public InvoiceDTO findById(Integer id){
        return invoiceService.findById(id);
    }

    @POST
    @Path("/orders/{orderId}/invoice")
    public InvoiceDTO createInvoice(@PathParam("orderId") Integer orderId){
        return invoiceService.createInvoice(orderId);
    }
}
