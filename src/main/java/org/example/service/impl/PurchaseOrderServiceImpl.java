package org.example.service.impl;

import org.example.dao.PurchaseOrderDao;
import org.example.dao.impl.PurchaseOrderImpl;
import org.example.dto.PurchaseOrderDTO;
import org.example.model.PurchaseOrder;
import org.example.service.PurchaseOrderService;

import java.util.ArrayList;
import java.util.List;

public class PurchaseOrderServiceImpl implements PurchaseOrderService {

    private final PurchaseOrderDao purchaseOrderDao;

    public PurchaseOrderServiceImpl(){
        purchaseOrderDao = new PurchaseOrderImpl();
    }

    @Override
    public PurchaseOrderDTO findById(Integer id) {
        PurchaseOrder purchaseOrder = purchaseOrderDao.findById(id);
        PurchaseOrderDTO purchaseOrderDTO = new PurchaseOrderDTO(purchaseOrder);
        return purchaseOrderDTO;
    }

    @Override
    public List<PurchaseOrderDTO> findAllOrders() {
        List<PurchaseOrder> purchaseOrders = purchaseOrderDao.findAllOrders();
        List<PurchaseOrderDTO> purchaseOrderDTOs = new ArrayList<>();
        for(PurchaseOrder po : purchaseOrders){
            purchaseOrderDTOs.add(new PurchaseOrderDTO(po));
        }
        return purchaseOrderDTOs;
    }

    @Override
    public List<PurchaseOrderDTO> findBySupplierId(Integer supplierId) {
        List<PurchaseOrder> purchaseOrders = purchaseOrderDao.findBySupplierId(supplierId);
        List<PurchaseOrderDTO> purchaseOrderDTOs = new ArrayList<>();
        for(PurchaseOrder po : purchaseOrders){
            purchaseOrderDTOs.add(new PurchaseOrderDTO(po));
        }
        return purchaseOrderDTOs;
    }
}
