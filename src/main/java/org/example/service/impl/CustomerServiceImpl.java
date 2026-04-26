package org.example.service.impl;

import org.example.dao.CustomerDao;
import org.example.dao.OrderDetailDao;
import org.example.dao.impl.CustomerDaoImpl;
import org.example.dao.impl.OrderDetailDaoImpl;
import org.example.dto.CustomerDTO;
import org.example.model.Customer;
import org.example.service.CustomerService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class CustomerServiceImpl implements CustomerService {
    private final CustomerDao customerDao;
    private final OrderDetailDao orderDetailDao;

    public CustomerServiceImpl() {
        this.customerDao = new CustomerDaoImpl();
        this.orderDetailDao = new OrderDetailDaoImpl();
    }

    public void update(Integer id, CustomerDTO dto) {

        Customer customer = customerDao.findById(id);

        if (customer == null) {
            throw new RuntimeException("Customer not found with id: " + id);
        }

        // Core fields
        if (dto.getCompany() != null) {
            customer.setCompany(dto.getCompany());
        }

        if (dto.getFirstName() != null) {
            customer.setFirstName(dto.getFirstName());
        }

        if (dto.getLastName() != null) {
            customer.setLastName(dto.getLastName());
        }

        if (dto.getEmailAddress() != null) {
            customer.setEmailAddress(dto.getEmailAddress());
        }

        if (dto.getJobTitle() != null) {
            customer.setJobTitle(dto.getJobTitle());
        }

        // Contact
        if (dto.getBusinessPhone() != null) {
            customer.setBusinessPhone(dto.getBusinessPhone());
        }

        // Address
        if (dto.getAddress() != null) {
            customer.setAddress(dto.getAddress());
        }

        if (dto.getCity() != null) {
            customer.setCity(dto.getCity());
        }

        if (dto.getStateProvince() != null) {
            customer.setStateProvince(dto.getStateProvince());
        }

        if (dto.getZipPostalCode() != null) {
            customer.setZipPostalCode(dto.getZipPostalCode());
        }

        if (dto.getCountryRegion() != null) {
            customer.setCountryRegion(dto.getCountryRegion());
        }


        // Persist update
        customerDao.save(customer);
    }


    public CustomerDTO getById(Integer id) {
        Customer customer = customerDao.findById(id);
        CustomerDTO customerDTO = new CustomerDTO(customer);
        return customerDTO;
    }

    public void delete(Integer id) {
        customerDao.delete(id);
    }

    public List<CustomerDTO> findAllCustomers() {
        List<Customer> customerList = customerDao.findAllCustomers();
        List<CustomerDTO> customerDTOList = new ArrayList<>();
        for(Customer customer:customerList){
            customerDTOList.add(new CustomerDTO(customer));
        }
        return customerDTOList;
    }

    @Override
    public BigDecimal getTotalSpendingByCustomerId(Integer customerId) {
//        Customer customer = customerDao.findById(customerId);
//        List<Order> orderList = orderDao.findByCustomerId(customerId);
//        List<OrderDetail> orderDetailList ;
//        BigDecimal total = BigDecimal.ZERO;
        //N+1 QUERY PROBLEM
//        for(Order order:orderList){
//            orderDetailList = orderDetailDao.findByOrderId(order.getId());
//            for(OrderDetail od:orderDetailList){
//                total = total.add(od.getUnitPrice().multiply(od.getQuantity()).multiply(BigDecimal.valueOf(1-od.getDiscount())));
//            }
//        }
        BigDecimal total = orderDetailDao.getTotalSpendingByCustomerId(customerId);
        return total;
    }

    @Override
    public CustomerDTO create(CustomerDTO dto) {
        Customer customer = new Customer();

        // Core fields
        if (dto.getCompany() != null) {
            customer.setCompany(dto.getCompany());
        }

        if (dto.getFirstName() != null) {
            customer.setFirstName(dto.getFirstName());
        }

        if (dto.getLastName() != null) {
            customer.setLastName(dto.getLastName());
        }

        if (dto.getEmailAddress() != null) {
            customer.setEmailAddress(dto.getEmailAddress());
        }

        if (dto.getJobTitle() != null) {
            customer.setJobTitle(dto.getJobTitle());
        }

        // Contact
        if (dto.getBusinessPhone() != null) {
            customer.setBusinessPhone(dto.getBusinessPhone());
        }

        // Address
        if (dto.getAddress() != null) {
            customer.setAddress(dto.getAddress());
        }

        if (dto.getCity() != null) {
            customer.setCity(dto.getCity());
        }

        if (dto.getStateProvince() != null) {
            customer.setStateProvince(dto.getStateProvince());
        }

        if (dto.getZipPostalCode() != null) {
            customer.setZipPostalCode(dto.getZipPostalCode());
        }

        if (dto.getCountryRegion() != null) {
            customer.setCountryRegion(dto.getCountryRegion());
        }

        customerDao.save(customer);
        return new CustomerDTO(customer);

    }

}
