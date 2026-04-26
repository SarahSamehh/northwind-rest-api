package org.example.dto;

import lombok.Getter;
import org.example.model.Order;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
public class OrderDTO {
    private Integer id;
    private Integer employeeId;
    private Integer customerId;
    private Integer shipperId;
    private Byte taxStatusId;
    private Byte statusId;
//
//    private Instant orderDate;
//    private Instant shippedDate;
//    private Instant paidDate;

    private String shipName;
    private String shipAddress;
    private String shipCity;
    private String shipStateProvince;
    private String shipZipPostalCode;
    private String shipCountryRegion;

    private BigDecimal shippingFee;
    private BigDecimal taxes;
    private Double taxRate;

    private String paymentType;
    private String notes;

    public OrderDTO(Order order){
        this.id = order.getId();
        if (order.getCustomer() != null) {
            this.customerId = order.getCustomer().getId();
        }
        if(order.getEmployee() != null){
            this.employeeId = order.getEmployee().getId();

        }
        if(order.getShipper() != null){
            this.shipperId = order.getShipper().getId();
        }

        if (order.getTaxStatus() != null) {
            this.taxStatusId = order.getTaxStatus().getId();
        }
        if(order.getStatus() != null){
            this.statusId = order.getStatus().getId();
        }

//        this.orderDate = order.getOrderDate();
//        this.shippedDate = order.getShippedDate();
//        this.paidDate = order.getPaidDate();
        this.shipName = order.getShipName();
        this.shipAddress = order.getShipAddress();
        this.shipCity = order.getShipCity();
        this.shipStateProvince = order.getShipStateProvince();
        this.shipZipPostalCode = order.getShipZipPostalCode();
        this.shipCountryRegion = order.getShipCountryRegion();
        this.shippingFee = order.getShippingFee();
        this.taxes = order.getTaxes();
        this.taxRate = order.getTaxRate();
        this.paymentType = order.getPaymentType();
        this.notes = order.getNotes();
        this.paymentType = order.getPaymentType();
        this.notes = order.getNotes();
    }
}
