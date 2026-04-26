package org.example.dto;

import lombok.Getter;
import org.example.model.Customer;

@Getter
public class CustomerDTO {
    private Integer id;

    private String company;

    private String firstName;
    private String lastName;

    private String emailAddress;

    private String jobTitle;

    private String businessPhone;

    private String address;
    private String city;
    private String stateProvince;
    private String zipPostalCode;
    private String countryRegion;

    public CustomerDTO(Customer customer){
        this.id = customer.getId();
        this.company = customer.getCompany();
        this.firstName = customer.getFirstName();
        this.lastName = customer.getLastName();
        this.emailAddress = customer.getEmailAddress();
        this.jobTitle = customer.getJobTitle();
        this.businessPhone = customer.getBusinessPhone();
        this.address = customer.getAddress();
        this.city = customer.getCity();
        this.stateProvince = customer.getStateProvince();
        this.zipPostalCode = customer.getZipPostalCode();
        this.countryRegion = customer.getCountryRegion();
    }

}
