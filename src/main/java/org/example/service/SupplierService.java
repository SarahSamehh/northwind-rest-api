package org.example.service;

import org.example.dto.SupplierDTO;
import org.example.model.Supplier;

public interface SupplierService {
    public void update(Integer id,SupplierDTO s);
    public void delete(Integer id);
    public SupplierDTO findById(Integer id);
}
