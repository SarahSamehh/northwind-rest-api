package org.example.dao;


import org.example.model.Shipper;

public interface ShipperDao {
    public void save(Shipper s);
    public void delete(Integer id);
    public Shipper findById(Integer id);
}
