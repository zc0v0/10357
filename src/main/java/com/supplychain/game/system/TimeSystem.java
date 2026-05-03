package com.supplychain.game.system;

import com.supplychain.game.GameState;
import com.supplychain.game.model.PurchaseOrder;
import com.supplychain.game.model.Supplier;

import java.util.Iterator;
import java.util.Random;

public class TimeSystem {
    private GameState gameState;
    private Random random;
    
    private double dailyOperatingCost;

    public TimeSystem(GameState gameState) {
        this.gameState = gameState;
        this.random = new Random();
        this.dailyOperatingCost = 5000.0;
    }

    public void processDay() {
        processDailyCosts();
        processPurchaseOrders();
        processSupplierDisruptions();
        
        if (gameState.getCurrentDay() % 7 == 0) {
            gameState.getEventSystem().triggerRandomEvent();
        }
    }
    
    private void processDailyCosts() {
        double cost = dailyOperatingCost;
        if (gameState.getRndSystem().isRndInProgress()) {
            cost += gameState.getRndSystem().getDailyCost();
        }
        gameState.setMoney(gameState.getMoney() - cost);
    }
    
    private void processPurchaseOrders() {
        int currentDay = gameState.getCurrentDay();
        Iterator<PurchaseOrder> iterator = gameState.getPurchaseOrders().iterator();
        
        while (iterator.hasNext()) {
            PurchaseOrder order = iterator.next();
            if ("PENDING".equals(order.getStatus())) {
                if (currentDay >= order.getEstimatedDeliveryDay()) {
                    if (shouldDeliver(order)) {
                        deliverOrder(order);
                    } else if (currentDay > order.getEstimatedDeliveryDay() + 7) {
                        if (random.nextDouble() < 0.3) {
                            deliverOrder(order);
                        }
                    }
                }
            }
        }
    }
    
    private boolean shouldDeliver(PurchaseOrder order) {
        Supplier supplier = order.getSupplier();
        double deliveryProbability = supplier.getReliability();
        
        if (supplier.isDisrupted()) {
            deliveryProbability *= 0.3;
        }
        
        return random.nextDouble() < deliveryProbability;
    }
    
    private void deliverOrder(PurchaseOrder order) {
        int currentDay = gameState.getCurrentDay();
        order.setActualDeliveryDay(currentDay);
        order.setStatus("DELIVERED");
        
        checkQualityIssues(order);
        
        int usableQuantity = order.getUsableQuantity();
        if (usableQuantity > 0) {
            gameState.getInventory().addComponent(
                order.getComponent(), 
                usableQuantity, 
                order.getSupplier()
            );
        }
        
        if (order.isHasQualityIssue()) {
            gameState.addEventLog(String.format(
                "采购订单到货：%s x %d（来自%s），存在品质问题，可用数量：%d",
                order.getComponent().getName(),
                order.getQuantity(),
                order.getSupplier().getName(),
                usableQuantity
            ));
        } else {
            gameState.addEventLog(String.format(
                "采购订单到货：%s x %d（来自%s）",
                order.getComponent().getName(),
                order.getQuantity(),
                order.getSupplier().getName()
            ));
        }
        
        if (gameState.getBom().isFulfilledByInventory(gameState.getInventory())) {
            gameState.addEventLog("BOM物料已配齐，可以开始原型测试阶段！");
        }
    }
    
    private void checkQualityIssues(PurchaseOrder order) {
        Supplier supplier = order.getSupplier();
        double qualityFailureChance = 1.0 - supplier.getReliability();
        
        if (random.nextDouble() < qualityFailureChance) {
            order.setHasQualityIssue(true);
            order.setQualityIssueRatio(0.1 + random.nextDouble() * 0.4);
        }
    }
    
    private void processSupplierDisruptions() {
        for (Supplier supplier : gameState.getSuppliers()) {
            if (supplier.isDisrupted()) {
                supplier.decreaseDisruptionDay();
                if (!supplier.isDisrupted()) {
                    gameState.addEventLog(String.format(
                        "供应商%s恢复正常供应",
                        supplier.getName()
                    ));
                }
            }
        }
    }

    public double getDailyOperatingCost() {
        return dailyOperatingCost;
    }

    public void setDailyOperatingCost(double dailyOperatingCost) {
        this.dailyOperatingCost = dailyOperatingCost;
    }
}
