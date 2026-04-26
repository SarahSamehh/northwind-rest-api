package org.example.dao;

import org.example.model.Employee;

import java.util.List;

public interface EmployeeDao {
    public void save(Employee e);
    public Employee findById(Integer id);
    public void delete(Integer id);
    public List<Employee> findAllEmployees();
    public Employee findByPhone(String phone);
}
