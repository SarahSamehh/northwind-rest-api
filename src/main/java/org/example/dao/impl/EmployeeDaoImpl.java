package org.example.dao.impl;

import jakarta.persistence.EntityManager;
import org.example.EntityManagerContext;
import org.example.dao.EmployeeDao;
import org.example.model.Employee;

import java.util.List;

public class EmployeeDaoImpl implements EmployeeDao {

    private EntityManager em(){
        return EntityManagerContext.get();
    }

    @Override
    public void save(Employee e) {
        em().persist(e);
    }

    @Override
    public Employee findById(Integer id) {
       return em().find(Employee.class, id);
    }

    @Override
    public void delete(Integer id) {
        em().remove(findById(id));
    }

    @Override
    public List<Employee> findAllEmployees() {
        List<Employee> employees = em().createQuery("SELECT e FROM Employee e", Employee.class).getResultList();
        return employees;
    }

    @Override
    public Employee findByPhone(String phone) {
        Employee employee = em().createQuery("SELECT e FROM Employee e WHERE e.mobilePhone = :phone", Employee.class).setParameter("phone", phone).getSingleResult();
        return employee;
    }

}
