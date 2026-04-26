package org.example.service;

import org.example.dto.EmployeeDTO;
import org.example.model.Employee;

import java.util.List;

public interface EmployeeService {
    public void update(Integer id,EmployeeDTO e);
    public EmployeeDTO findById(Integer id);
    public void delete(Integer id);
    public List<EmployeeDTO> findAllEmployees();
    public EmployeeDTO findByPhone(String phone);
}
