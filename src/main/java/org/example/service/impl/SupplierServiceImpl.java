package org.example.service.impl;

import org.example.dao.SupplierDao;
import org.example.dao.impl.SupplierDaoImpl;
import org.example.dto.SupplierDTO;
import org.example.model.Supplier;
import org.example.service.SupplierService;

public class SupplierServiceImpl implements SupplierService {

    private final SupplierDao supplierDao;

    public SupplierServiceImpl(){
        this.supplierDao = new SupplierDaoImpl();
    }

    @Override
    public void update(Integer id, SupplierDTO dto) {
        Supplier supplier = supplierDao.findById(id);

        if (supplier == null) {
            throw new RuntimeException("Supplier with ID " + id + " not found.");
        }

        if (dto.getCompany() != null) {
            supplier.setCompany(dto.getCompany());
        }

        if (dto.getEmailAddress() != null) {
            supplier.setEmailAddress(dto.getEmailAddress());
        }

        if (dto.getJobTitle() != null) {
            supplier.setJobTitle(dto.getJobTitle());
        }

        if (dto.getBusinessPhone() != null) {
            supplier.setBusinessPhone(dto.getBusinessPhone());
        }

        if (dto.getCity() != null) {
            supplier.setCity(dto.getCity());
        }

        if (dto.getCountryRegion() != null) {
            supplier.setCountryRegion(dto.getCountryRegion());
        }




        supplierDao.save(supplier);
    }

    @Override
    public void delete(Integer id) {
        supplierDao.delete(id);
    }

    @Override
    public SupplierDTO findById(Integer id) {
        Supplier supplier = supplierDao.findById(id);
        SupplierDTO supplierDTO = new SupplierDTO(supplier);
        return supplierDTO;
    }
}
