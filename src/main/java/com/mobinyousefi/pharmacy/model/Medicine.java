package com.mobinyousefi.pharmacy.model;

import java.math.BigDecimal;

/**
 * Project: Pharmacy Management System
 * File: Medicine.java
 * Author: Mobin Yousefi (GitHub: github.com/mobinyousefi-cs)
 * Description: Domain model representing a medicine record in the system.
 */
public class Medicine {

    private Long id;
    private String name;
    private String manufacturer;
    private BigDecimal unitPrice;
    private int stockQuantity;

    public Medicine() {
    }

    public Medicine(Long id, String name, String manufacturer, BigDecimal unitPrice, int stockQuantity) {
        this.id = id;
        this.name = name;
        this.manufacturer = manufacturer;
        this.unitPrice = unitPrice;
        this.stockQuantity = stockQuantity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }
}
