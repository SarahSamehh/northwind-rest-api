package org.example.dto;

import lombok.Getter;
import org.example.model.Employee;

@Getter
public class EmployeeDTO {
    private Integer id;
    private String firstName;
    private String lastName;
    private String fullName; // Concatenated for convenience
    private String jobTitle;
    private String emailAddress;
    private String businessPhone;
    private String city;
    private String countryRegion;

    public EmployeeDTO(Employee employee) {
        this.id = employee.getId();
        this.firstName = employee.getFirstName();
        this.lastName = employee.getLastName();
        this.fullName = employee.getFirstName() + " " + employee.getLastName();
        this.jobTitle = employee.getJobTitle();
        this.emailAddress = employee.getEmailAddress();
        this.businessPhone = employee.getBusinessPhone();
        this.city = employee.getCity();
        this.countryRegion = employee.getCountryRegion();
    }

}
