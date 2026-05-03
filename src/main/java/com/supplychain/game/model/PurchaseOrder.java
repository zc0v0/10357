package com.supplychain.game.model;

public class PurchaseOrder {
    private String id;
    private Component component;
    private Supplier supplier;
    private int quantity;
    private double unitPrice;
    private double totalAmount;
    private int orderDay;
    private int estimatedDeliveryDay;
    private int actualDeliveryDay;
    private String status;
    private boolean hasQualityIssue;
    private double qualityIssueRatio;

    public PurchaseOrder(Component component, Supplier supplier, int quantity, int orderDay) {
        this.component = component;
        this.supplier = supplier;
        this.quantity = quantity;
        this.orderDay = orderDay;
        this.unitPrice = component.getPriceForSupplier(supplier);
        this.totalAmount = unitPrice * quantity;
        this.estimatedDeliveryDay = orderDay + supplier.getLeadTimeDays();
        this.status = "PENDING";
        this.hasQualityIssue = false;
        this.qualityIssueRatio = 0.0;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Component getComponent() {
        return component;
    }

    public void setComponent(Component component) {
        this.component = component;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public int getOrderDay() {
        return orderDay;
    }

    public void setOrderDay(int orderDay) {
        this.orderDay = orderDay;
    }

    public int getEstimatedDeliveryDay() {
        return estimatedDeliveryDay;
    }

    public void setEstimatedDeliveryDay(int estimatedDeliveryDay) {
        this.estimatedDeliveryDay = estimatedDeliveryDay;
    }

    public int getActualDeliveryDay() {
        return actualDeliveryDay;
    }

    public void setActualDeliveryDay(int actualDeliveryDay) {
        this.actualDeliveryDay = actualDeliveryDay;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isHasQualityIssue() {
        return hasQualityIssue;
    }

    public void setHasQualityIssue(boolean hasQualityIssue) {
        this.hasQualityIssue = hasQualityIssue;
    }

    public double getQualityIssueRatio() {
        return qualityIssueRatio;
    }

    public void setQualityIssueRatio(double qualityIssueRatio) {
        this.qualityIssueRatio = qualityIssueRatio;
    }
    
    public int getUsableQuantity() {
        if (hasQualityIssue) {
            return (int) Math.floor(quantity * (1 - qualityIssueRatio));
        }
        return quantity;
    }
    
    public int getDaysRemaining(int currentDay) {
        return Math.max(0, estimatedDeliveryDay - currentDay);
    }
    
    public boolean isDelayed(int currentDay) {
        return currentDay > estimatedDeliveryDay && "PENDING".equals(status);
    }
}
