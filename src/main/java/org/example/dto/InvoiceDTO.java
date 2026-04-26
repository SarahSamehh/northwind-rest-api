package org.example.dto;

import lombok.Getter;
import org.example.model.Invoice;

import java.math.BigDecimal;

@Getter
public class InvoiceDTO {
    private Integer id;
    private Integer orderId;

    private BigDecimal tax;
    private BigDecimal shipping;
    private BigDecimal amountDue;


    public InvoiceDTO(Invoice entity) {
        if (entity == null) return;

        this.id = entity.getId();
        this.tax = entity.getTax();
        this.shipping = entity.getShipping();
        this.amountDue = entity.getAmountDue();

        if (entity.getOrder() != null) {
            this.orderId = entity.getOrder().getId();
        }
    }
}