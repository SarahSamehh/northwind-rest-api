package org.example.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.Getter;

import org.example.model.PurchaseOrder;

import java.math.BigDecimal;

@Getter
public class PurchaseOrderDTO {
    private Integer id;

    private Integer supplierId;
    private String supplierName;
    private Integer createdByEmployeeId;
    private String createdByEmployeeName;
    private Integer statusId;
    private String statusLabel;



    private BigDecimal shippingFee;
    private BigDecimal taxes;
    private BigDecimal paymentAmount;
    private String paymentMethod;

    private String notes;

    /**
     * Safe Mapping Constructor
     */
    public PurchaseOrderDTO(PurchaseOrder entity) {
        if (entity == null) return;

        this.id = entity.getId();

        this.shippingFee = entity.getShippingFee();
        this.taxes = entity.getTaxes();
        this.paymentAmount = entity.getPaymentAmount();
        this.paymentMethod = entity.getPaymentMethod();
        this.notes = entity.getNotes();

        if (entity.getSupplier() != null) {
            this.supplierId = entity.getSupplier().getId();
            this.supplierName = entity.getSupplier().getCompany();
        }

        if (entity.getCreatedBy() != null) {
            this.createdByEmployeeId = entity.getCreatedBy().getId();
            this.createdByEmployeeName = entity.getCreatedBy().getFirstName() + " " + entity.getCreatedBy().getLastName();
        }

        if (entity.getStatus() != null) {
            this.statusId = entity.getStatus().getId();
            this.statusLabel = entity.getStatus().getStatus();
        }
    }
}