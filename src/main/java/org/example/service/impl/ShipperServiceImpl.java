package org.example.service.impl;

import org.example.dao.ShipperDao;
import org.example.dao.impl.ShipperDaoImpl;
import org.example.dto.ShipperDTO;
import org.example.model.Shipper;
import org.example.service.ShipperService;

public class ShipperServiceImpl implements ShipperService {

    private final ShipperDao shipperDao;

    public ShipperServiceImpl(){
        this.shipperDao = new ShipperDaoImpl();
    }

    @Override
    public void update(Integer id,ShipperDTO dto) {
        Shipper shipper = shipperDao.findById(id);
        if(shipper == null){
            throw new RuntimeException("Shipper with ID " + id + " not found.");
        }

        if (dto.getCompany() != null) {
            shipper.setCompany(dto.getCompany());
        }

        if (dto.getEmailAddress() != null) {
            shipper.setEmailAddress(dto.getEmailAddress());
        }

        if (dto.getBusinessPhone() != null) {
            shipper.setBusinessPhone(dto.getBusinessPhone());
        }

        if (dto.getCity() != null) {
            shipper.setCity(dto.getCity());
        }

        if (dto.getCountryRegion() != null) {
            shipper.setCountryRegion(dto.getCountryRegion());
        }

        if (dto.getContactName() != null && !dto.getContactName().trim().isEmpty()) {

            String fullName = dto.getContactName().trim();
            int lastSpaceIndex = fullName.lastIndexOf(' ');

            if (lastSpaceIndex != -1) {
                shipper.setFirstName(fullName.substring(0, lastSpaceIndex));
                shipper.setLastName(fullName.substring(lastSpaceIndex + 1));
            } else {
                shipper.setFirstName(fullName);
                shipper.setLastName("");
            }
        }
        shipperDao.save(shipper);
    }

    @Override
    public void delete(Integer id) {
        shipperDao.delete(id);
    }

    @Override
    public ShipperDTO findById(Integer id) {
        Shipper shipper = shipperDao.findById(id);
        ShipperDTO shipperDTO = new ShipperDTO(shipper);
        return shipperDTO;
    }
}
