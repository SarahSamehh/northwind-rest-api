package org.example.controller;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.example.dto.PurchaseOrderDTO;
import org.example.model.PurchaseOrder;
import org.example.service.PurchaseOrderService;
import org.example.service.impl.PurchaseOrderServiceImpl;

import java.util.List;


@Path("/purchaseorders")

@Produces(MediaType.APPLICATION_JSON)
public class PurchaseOrderController {
    private final PurchaseOrderService purchaseOrderService;

    public PurchaseOrderController(){
        this.purchaseOrderService = new PurchaseOrderServiceImpl();
    }

    @GET
    @Path("/{id}")
    public PurchaseOrderDTO findById(@PathParam("id") Integer id){
        return purchaseOrderService.findById(id);
    }

    @GET
    public List<PurchaseOrderDTO> findAllOrders(){
        return purchaseOrderService.findAllOrders();
    }

    @GET
    @Path("/supplier/{id}")
    public List<PurchaseOrderDTO> findBySupplierId(@PathParam("id")Integer supplierId){
        return purchaseOrderService.findBySupplierId(supplierId);
    }
}
