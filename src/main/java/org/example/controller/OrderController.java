package org.example.controller;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.example.dto.OrderDTO;
import org.example.model.Order;
import org.example.model.OrderDetail;
import org.example.service.OrderService;
import org.example.service.impl.OrderServiceImpl;

import java.math.BigDecimal;
import java.util.List;

@Path("/orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OrderController {
    public OrderService orderService;

    public OrderController() {
        this.orderService = new OrderServiceImpl();
    }

    @GET
    public List<OrderDTO> getAllOrders(){
        return orderService.findAllOrders();
    }
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public OrderDTO getOrderById(@PathParam("id") Integer id){
        return orderService.findById(id);
    }
    @GET
    @Path("/customers/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public List<OrderDTO> getOrderByCustomerId(@PathParam("id") Integer id){
        return orderService.getOrderByCustomerId(id);
    }

    @GET
    @Path("/shippers/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public List<OrderDTO> getOrderByShipperId(@PathParam("id") Integer id){
        return orderService.findByShipperId(id);
    }

    @GET
    @Path("/{id}/total")
    @Produces(MediaType.APPLICATION_JSON)
    public BigDecimal getOrderTotal(@PathParam("id") Integer id){
        return orderService.getOrderTotal(id);
    }

    @PUT
    @Path("/{id}")
    public void updateOrder(@PathParam("id") Integer id, OrderDTO orderDTO){
        orderService.update(id,orderDTO);
    }

    @DELETE
    @Path("/{id}")
    public void deleteOrder(@PathParam("id") Integer id){
        orderService.delete(id);
    }

//    @POST
//    public void createOrder(CreateOrderRequest createOrderRequest){
//        orderService.createOrder(customerId,orderDetails);
//    }


}
