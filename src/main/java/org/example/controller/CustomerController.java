package org.example.controller;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.example.dto.CustomerDTO;
import org.example.service.CustomerService;
import org.example.service.impl.CustomerServiceImpl;

import java.math.BigDecimal;
import java.util.List;

@Path("/customers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController() {
        this.customerService = new CustomerServiceImpl();
    }

    @GET
    public List<CustomerDTO> findAllCustomers() {
        return customerService.findAllCustomers();
    }

    @PUT
    @Path("/{id}")
    public void update(@PathParam("id") Integer id, CustomerDTO customerDTO) {
        customerService.update(id, customerDTO);
    }

    @GET
    @Path("/{id}")
    public CustomerDTO findById(@PathParam("id") Integer id) {
        return customerService.getById(id);
    }

    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id") Integer id) {
        customerService.delete(id);
    }

    @GET
    @Path("/{id}/totalspending")
    public BigDecimal getTotalSpendingByCustomerId(@PathParam("id") Integer customerId){
        return  customerService.getTotalSpendingByCustomerId(customerId);
    }

    @POST
    public CustomerDTO create(CustomerDTO customerDTO){
        return customerService.create(customerDTO);
    }


}