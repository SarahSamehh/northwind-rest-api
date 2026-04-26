package org.example.controller;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.example.dto.SupplierDTO;
import org.example.service.SupplierService;
import org.example.service.impl.SupplierServiceImpl;

@Path("/suppliers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SupplierController {
    private final SupplierService supplierService;

    public SupplierController(){
        this.supplierService = new SupplierServiceImpl();
    }

    @PUT
    @Path("/{id}")
    public void update(@PathParam("id") Integer id, SupplierDTO s){
        supplierService.update(id,s);
    }
    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id")Integer id){
        supplierService.delete(id);

    }

    @GET
    @Path("/{id}")
    public SupplierDTO findById(@PathParam("id")Integer id){
        return supplierService.findById(id);
    }
}
