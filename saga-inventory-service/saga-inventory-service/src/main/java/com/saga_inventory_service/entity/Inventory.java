package com.saga_inventory_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Inventory {
    @Id@GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String productCode;
    private Integer availableQuantity;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getAvailanleQuantity() {
        return availableQuantity;
    }

    public void setAvailanleQuantity(Integer availanleQuantity) {
        this.availableQuantity = availanleQuantity;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }
}
