package org.example.dao.impl;

import jakarta.persistence.EntityManager;
import org.example.EntityManagerContext;
import org.example.dao.SupplierDao;
import org.example.model.Supplier;

public class SupplierDaoImpl implements SupplierDao {

    private EntityManager em(){
        return EntityManagerContext.get();
    }


    @Override
    public void save(Supplier s) {
        em().persist(s);
    }

    @Override
    public void delete(Integer id) {
        em().remove(findById(id));
    }

    @Override
    public Supplier findById(Integer id) {
        return em().find(Supplier.class, id);
    }
}
