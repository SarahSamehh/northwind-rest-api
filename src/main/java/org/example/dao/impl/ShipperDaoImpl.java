package org.example.dao.impl;

import jakarta.persistence.EntityManager;
import org.example.EntityManagerContext;
import org.example.dao.ShipperDao;
import org.example.model.Shipper;

public class ShipperDaoImpl implements ShipperDao {

    private EntityManager em(){
     return EntityManagerContext.get();
    }


    @Override
    public void save(Shipper s) {
        em().persist(s);
    }

    @Override
    public void delete(Integer id) {
        em().remove(findById(id));
    }

    @Override
    public Shipper findById(Integer id) {
        return em().find(Shipper.class, id);
    }
}
