package org.example.service;

import org.example.dto.CustomerDTO;
import org.example.model.Customer;

import java.math.BigDecimal;
import java.util.List;

public interface CustomerService {
    public void update(Integer id, CustomerDTO c);
    public CustomerDTO getById(Integer id);
    public void delete(Integer id);
    public List<CustomerDTO> findAllCustomers();
    public BigDecimal getTotalSpendingByCustomerId(Integer customerId);
    public CustomerDTO create(CustomerDTO customerDTO);


}
