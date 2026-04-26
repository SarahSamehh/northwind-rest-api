package org.example.dto;

import lombok.Getter;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.example.model.InventoryTransaction;
import java.time.Instant;

@Getter
public class InventoryTransactionDTO {
    private Integer id;
    private Integer quantity;
    private String comments;


    private Integer productId;
    private String productName;
    private Integer transactionTypeId;
    private String transactionTypeName;

    private Integer purchaseOrderId;
    private Integer customerOrderId;

    /**
     * Safe Mapping Constructor
     */
    public InventoryTransactionDTO(InventoryTransaction entity) {
        if (entity == null) return;

        this.id = entity.getId();
        this.quantity = entity.getQuantity();
        this.comments = entity.getComments();

        // Safe Relationship Handling
        if (entity.getProduct() != null) {
            this.productId = entity.getProduct().getId();
            this.productName = entity.getProduct().getProductName();
        }

        if (entity.getTransactionType() != null) {
            this.transactionTypeName = entity.getTransactionType().getTypeName();
        }

        if (entity.getPurchaseOrder() != null) {
            this.purchaseOrderId = entity.getPurchaseOrder().getId();
        }

        if (entity.getCustomerOrder() != null) {
            this.customerOrderId = entity.getCustomerOrder().getId();
        }
    }
}
