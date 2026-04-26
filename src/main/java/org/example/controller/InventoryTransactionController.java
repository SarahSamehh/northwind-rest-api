package org.example.controller;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import lombok.Getter;
import org.example.dto.InventoryTransactionDTO;
import org.example.service.InventoryTransactionService;
import org.example.service.impl.InventoryTransactionServiceImpl;

import java.math.BigDecimal;
import java.util.List;

@Path("/inventorytransactions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class InventoryTransactionController{

    private final InventoryTransactionService inventoryTransactionService;


    public InventoryTransactionController(){
        this.inventoryTransactionService = new InventoryTransactionServiceImpl();
    }

    @GET
    @Path("orders" +
            "/{orderId}")
    public List<InventoryTransactionDTO> findByOrderId(@PathParam("orderId") Integer orderId){
        return  inventoryTransactionService.findByOrderId(orderId);
    }

    @GET
    @Path("products/{productId}")
    public List<InventoryTransactionDTO> findByProductId(@PathParam("productId") Integer productId){
        return  inventoryTransactionService.findByOrderId(productId);
    }
    @GET
    @Path("/{productId}/totalreceived")
    public BigDecimal getTotalReceivedForProduct(@PathParam("productId")Integer productId){
        return  inventoryTransactionService.getTotalReceivedForProduct(productId);
    }

    }
