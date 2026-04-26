package org.example.dao;

import org.example.model.Customer;

import java.util.List;

public interface CustomerDao {
    public void save(Customer c);
    public Customer findById(Integer id);
    public void delete(Integer id);
    public List<Customer> findAllCustomers();
    public Customer getCustomerByName(String email);
}
