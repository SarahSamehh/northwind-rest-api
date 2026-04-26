package org.example.dao;

import org.example.model.Supplier;

public interface SupplierDao{
    public void save(Supplier s);
    public void delete(Integer id);
    public Supplier findById(Integer id);
}
