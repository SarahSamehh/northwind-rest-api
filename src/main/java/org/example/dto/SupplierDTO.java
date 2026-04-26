package org.example.dto;

import lombok.Getter;
import org.example.model.Supplier;

@Getter
public class SupplierDTO {
    private Integer id;
    private String company;
    private String contactName;
    private String jobTitle;
    private String emailAddress;
    private String businessPhone;
    private String city;
    private String countryRegion;

    public SupplierDTO(Supplier entity) {
        if (entity == null) return;

        this.id = entity.getId();
        this.company = entity.getCompany();
        this.jobTitle = entity.getJobTitle();
        this.emailAddress = entity.getEmailAddress();
        this.businessPhone = entity.getBusinessPhone();
        this.city = entity.getCity();
        this.countryRegion = entity.getCountryRegion();

        String fName = (entity.getFirstName() != null) ? entity.getFirstName() : "";
        String lName = (entity.getLastName() != null) ? entity.getLastName() : "";
        this.contactName = (fName + " " + lName).trim();
    }
}
