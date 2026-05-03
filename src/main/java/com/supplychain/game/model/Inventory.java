package com.supplychain.game.model;

import java.util.HashMap;
import java.util.Map;

public class Inventory {
    private Map<String, InventoryItem> items;

    public Inventory() {
        this.items = new HashMap<>();
    }

    public void addComponent(Component component, int quantity, Supplier supplier) {
        String key = component.getId();
        if (items.containsKey(key)) {
            InventoryItem existing = items.get(key);
            existing.setQuantity(existing.getQuantity() + quantity);
        } else {
            items.put(key, new InventoryItem(component, quantity, supplier));
        }
    }
    
    public boolean removeComponent(Component component, int quantity) {
        String key = component.getId();
        if (!items.containsKey(key)) {
            return false;
        }
        
        InventoryItem item = items.get(key);
        if (item.getQuantity() < quantity) {
            return false;
        }
        
        item.setQuantity(item.getQuantity() - quantity);
        if (item.getQuantity() == 0) {
            items.remove(key);
        }
        
        return true;
    }
    
    public int getQuantity(Component component) {
        String key = component.getId();
        if (items.containsKey(key)) {
            return items.get(key).getQuantity();
        }
        return 0;
    }
    
    public double getTotalInventoryValue() {
        double total = 0.0;
        for (InventoryItem item : items.values()) {
            total += item.getComponent().getBasePrice() * item.getQuantity();
        }
        return total;
    }

    public Map<String, InventoryItem> getItems() {
        return items;
    }

    public void setItems(Map<String, InventoryItem> items) {
        this.items = items;
    }
}
