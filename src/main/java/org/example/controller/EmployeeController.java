package org.example.controller;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.example.dto.EmployeeDTO;
import org.example.service.EmployeeService;
import org.example.service.impl.EmployeeServiceImpl;

import java.util.List;

@Path("/employees")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController() {
        this.employeeService = new EmployeeServiceImpl();
    }

//    @GET
//    public List<EmployeeDTO> findAllEmployees() {
//        return employeeService.findAllEmployees();
//    }

    @PUT
    @Path("/{id}")
    public void update(@PathParam("id") Integer id, EmployeeDTO employeeDTO) {
        employeeService.update(id, employeeDTO);
    }

    @GET
    @Path("/{id}")
    public EmployeeDTO findById(@PathParam("id") Integer id) {
        return employeeService.findById(id);
    }

    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id") Integer id) {
        employeeService.delete(id);
    }

    @GET
    public EmployeeDTO findByPhone(@QueryParam("phone")String phone) {
        return employeeService.findByPhone(phone);
    }
}