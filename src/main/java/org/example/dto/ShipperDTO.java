package org.example.dto;

import lombok.Getter;

import org.example.model.Shipper;

@Getter
public class ShipperDTO {
    private Integer id;
    private String company;
    private String contactName;
    private String emailAddress;
    private String businessPhone;
    private String city;
    private String countryRegion;


    public ShipperDTO(Shipper entity) {
        if (entity == null) return;

        this.id = entity.getId();
        this.company = entity.getCompany();

        String fName = (entity.getFirstName() != null) ? entity.getFirstName() : "";
        String lName = (entity.getLastName() != null) ? entity.getLastName() : "";
        this.contactName = (fName + " " + lName).trim();

        this.emailAddress = entity.getEmailAddress();
        this.businessPhone = entity.getBusinessPhone();
        this.city = entity.getCity();
        this.countryRegion = entity.getCountryRegion();
    }
}
