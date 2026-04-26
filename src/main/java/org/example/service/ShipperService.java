package org.example.service;

import org.example.dto.ShipperDTO;
import org.example.model.Shipper;

public interface ShipperService {
    public void update(Integer id,ShipperDTO s);
    public void delete(Integer id);
    public ShipperDTO findById(Integer id);
}
