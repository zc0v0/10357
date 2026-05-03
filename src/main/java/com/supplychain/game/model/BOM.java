package com.supplychain.game.model;

import java.util.ArrayList;
import java.util.List;

public class BOM {
    private List<BOMItem> items;

    public BOM() {
        this.items = new ArrayList<>();
    }

    public void addItem(Component component, int quantity) {
        items.add(new BOMItem(component, quantity));
    }
    
    public double calculateTotalCost(Supplier supplier) {
        double total = 0.0;
        for (BOMItem item : items) {
            total += item.getComponent().getPriceForSupplier(supplier) * item.getQuantity();
        }
        return total;
    }
    
    public boolean isFulfilledByInventory(Inventory inventory) {
        for (BOMItem item : items) {
            int stock = inventory.getQuantity(item.getComponent());
            if (stock < item.getQuantity()) {
                return false;
            }
        }
        return true;
    }

    public List<BOMItem> getItems() {
        return items;
    }

    public void setItems(List<BOMItem> items) {
        this.items = items;
    }
}
