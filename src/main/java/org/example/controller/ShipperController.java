package org.example.controller;


import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.example.dto.ShipperDTO;
import org.example.service.ShipperService;
import org.example.service.impl.ShipperServiceImpl;

@Path("/shippers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ShipperController {
    private final ShipperService shipperService;

    public ShipperController(){
        this.shipperService = new ShipperServiceImpl();
    }

    @PUT
    @Path("/{id}")
    public void update(@PathParam("id") Integer id, ShipperDTO s){
        shipperService.update(id,s);
    }

    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id")Integer id){
        shipperService.delete(id);
    }

    @GET
    @Path("/{id}")
    public ShipperDTO findById(@PathParam("id")Integer id){
        return shipperService.findById(id);
    }
}
