package org.example.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import org.example.model.Product;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;

@Getter
public class ProductDTO {

    private Integer id;

    private String supplierIds;


    private String productCode;

    private String productName;

    private String description;

    private BigDecimal standardCost;

    private BigDecimal listPrice;

    private String quantityPerUnit;

    private String category;

    public ProductDTO(Product product) {
        this.id = product.getId();
        this.supplierIds = product.getSupplierIds();
        this.productCode = product.getProductCode();
        this.productName = product.getProductName();
        if(product.getDescription() != null){
            this.description = product.getDescription();
        }
        this.standardCost = product.getStandardCost();
        this.listPrice = product.getListPrice();
        this.quantityPerUnit = product.getQuantityPerUnit();
        this.category = product.getCategory();
    }

}
