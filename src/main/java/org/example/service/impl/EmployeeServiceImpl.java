package org.example.service.impl;

import jakarta.persistence.EntityManager;
import org.example.EntityManagerContext;
import org.example.dao.EmployeeDao;
import org.example.dao.impl.EmployeeDaoImpl;
import org.example.dto.EmployeeDTO;
import org.example.model.Employee;
import org.example.service.EmployeeService;

import java.util.ArrayList;
import java.util.List;

public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeDao employeeDao;

    private EntityManager em(){
        return EntityManagerContext.get();
    }
    public EmployeeServiceImpl(){
        employeeDao = new EmployeeDaoImpl();
    }


    @Override
    public void update(Integer id, EmployeeDTO dto) {
        Employee employee = em().find(Employee.class, id);
        if (employee == null) {
            throw new RuntimeException("Employee not found with id: " + id);
        }

        if (dto.getFirstName() != null) employee.setFirstName(dto.getFirstName());
        if (dto.getLastName() != null) employee.setLastName(dto.getLastName());
        if (dto.getJobTitle() != null) employee.setJobTitle(dto.getJobTitle());
        if (dto.getEmailAddress() != null) employee.setEmailAddress(dto.getEmailAddress());
        if (dto.getBusinessPhone() != null) employee.setBusinessPhone(dto.getBusinessPhone());
        if (dto.getCity() != null) employee.setCity(dto.getCity());
        if (dto.getCountryRegion() != null) employee.setCountryRegion(dto.getCountryRegion());

        employeeDao.save(employee);
    }

    @Override
    public EmployeeDTO findById(Integer id) {
        Employee employee = em().find(Employee.class, id);
        EmployeeDTO employeeDTO = new EmployeeDTO(employee);
        return employeeDTO;
    }

    @Override
    public void delete(Integer id) {
        employeeDao.delete(id);
    }

    @Override
    public List<EmployeeDTO> findAllEmployees() {
        List<Employee> employees = employeeDao.findAllEmployees();
        List<EmployeeDTO> employeeDTOList = new ArrayList<>();
        for(Employee employee : employees){
            employeeDTOList.add(new EmployeeDTO(employee));
        }
        return employeeDTOList;
    }

    @Override
    public EmployeeDTO findByPhone(String phone) {
       Employee employee= employeeDao.findByPhone(phone);
       EmployeeDTO employeeDTO = new EmployeeDTO(employee);
       return employeeDTO;
    }
}
