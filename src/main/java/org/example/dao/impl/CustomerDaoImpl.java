package org.example.dao.impl;

import jakarta.persistence.EntityManager;
import org.example.EntityManagerContext;
import org.example.dao.CustomerDao;
import org.example.model.Customer;

import java.util.List;

public class CustomerDaoImpl implements CustomerDao {
    private EntityManager em(){
        return EntityManagerContext.get();
    }

    @Override
    public void save(Customer c) {
        em().persist(c);
    }

    @Override
    public Customer findById(Integer id) {
        return em().find(Customer.class, id);
    }

    @Override
    public void delete(Integer id) {
        em().remove(findById(id));
    }

    @Override
    public List<Customer> findAllCustomers() {
        List<Customer> customers = em().createQuery("SELECT c FROM Customer c", Customer.class).getResultList();
        return customers;
    }

    @Override
    public Customer getCustomerByName(String email) {
        Customer customer= em().createQuery("SELECT c FROM Customer c WHERE c.emailAddress = :email", Customer.class).setParameter("email", email).getSingleResult();
        return customer;
    }


}
