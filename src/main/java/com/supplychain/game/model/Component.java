package com.supplychain.game.model;

import java.util.HashMap;
import java.util.Map;

public class Component {
    private String id;
    private String name;
    private String description;
    private String status;
    private double reliability;
    private double basePrice;
    private Map<String, Double> supplierPrices;

    public Component(String id, String name, String description, String status, double reliability) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.status = status;
        this.reliability = reliability;
        this.supplierPrices = new HashMap<>();
        setBasePrices();
    }
    
    private void setBasePrices() {
        switch (id) {
            case "C001": basePrice = 85000.0; break;
            case "C002": basePrice = 35000.0; break;
            case "C003": basePrice = 28000.0; break;
            case "C004": basePrice = 15000.0; break;
            case "C005": basePrice = 42000.0; break;
            case "C006": basePrice = 55000.0; break;
            case "C007": basePrice = 72000.0; break;
            case "C008": basePrice = 22000.0; break;
            default: basePrice = 10000.0;
        }
    }
    
    public double getPriceForSupplier(Supplier supplier) {
        double priceMultiplier = supplier.getPriceMultiplier();
        return basePrice * priceMultiplier;
    }
    
    public int getLeadTimeForSupplier(Supplier supplier) {
        return supplier.getLeadTimeDays();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getReliability() {
        return reliability;
    }

    public void setReliability(double reliability) {
        this.reliability = reliability;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public Map<String, Double> getSupplierPrices() {
        return supplierPrices;
    }

    public void setSupplierPrices(Map<String, Double> supplierPrices) {
        this.supplierPrices = supplierPrices;
    }
}