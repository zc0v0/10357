package com.supplychain.game.model;

public class InventoryItem {
    private Component component;
    private int quantity;
    private Supplier supplier;

    public InventoryItem(Component component, int quantity, Supplier supplier) {
        this.component = component;
        this.quantity = quantity;
        this.supplier = supplier;
    }

    public Component getComponent() {
        return component;
    }

    public void setComponent(Component component) {
        this.component = component;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }
}
