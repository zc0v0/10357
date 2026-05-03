package com.supplychain.game.model;

public class BOMItem {
    private Component component;
    private int quantity;

    public BOMItem(Component component, int quantity) {
        this.component = component;
        this.quantity = quantity;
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
}
