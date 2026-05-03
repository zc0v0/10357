package com.supplychain.game.system;

import com.supplychain.game.GameState;
import com.supplychain.game.model.PurchaseOrder;

import java.util.ArrayList;
import java.util.List;

public class FinanceSystem {
    private GameState gameState;
    
    private List<FinancialTransaction> transactions;

    public FinanceSystem(GameState gameState) {
        this.gameState = gameState;
        this.transactions = new ArrayList<>();
    }
    
    public void recordTransaction(String type, String description, double amount) {
        transactions.add(new FinancialTransaction(
            gameState.getCurrentDay(),
            type,
            description,
            amount
        ));
    }
    
    public boolean canPlaceOrder(PurchaseOrder order) {
        return gameState.getMoney() >= order.getTotalAmount();
    }
    
    public void placeOrder(PurchaseOrder order) {
        if (!canPlaceOrder(order)) {
            return;
        }
        
        gameState.setMoney(gameState.getMoney() - order.getTotalAmount());
        gameState.getPurchaseOrders().add(order);
        
        recordTransaction("采购支出", 
            "采购 " + order.getComponent().getName() + " x " + order.getQuantity() + 
            " 来自 " + order.getSupplier().getName(),
            -order.getTotalAmount());
        
        gameState.addEventLog(String.format(
            "下达采购订单：%s x %d（来自%s），金额：%.0f元，预计到货日期：第%d天",
            order.getComponent().getName(),
            order.getQuantity(),
            order.getSupplier().getName(),
            order.getTotalAmount(),
            order.getEstimatedDeliveryDay()
        ));
    }
    
    public double calculateBurnRate() {
        double dailyCost = gameState.getTimeSystem().getDailyOperatingCost();
        if (gameState.getRndSystem().isRndInProgress()) {
            dailyCost += gameState.getRndSystem().getDailyCost();
        }
        if (gameState.getCertificationSystem().isCertificationInProgress()) {
            dailyCost += gameState.getCertificationSystem().getDailyCost();
        }
        return dailyCost;
    }
    
    public int getDaysUntilInsolvency() {
        double burnRate = calculateBurnRate();
        if (burnRate <= 0) {
            return Integer.MAX_VALUE;
        }
        return (int) Math.floor(gameState.getMoney() / burnRate);
    }
    
    public double getTotalSpent() {
        return transactions.stream()
            .filter(t -> t.getAmount() < 0)
            .mapToDouble(t -> -t.getAmount())
            .sum();
    }
    
    public double getTotalReceived() {
        return transactions.stream()
            .filter(t -> t.getAmount() > 0)
            .mapToDouble(t -> t.getAmount())
            .sum();
    }

    public List<FinancialTransaction> getTransactions() {
        return transactions;
    }
    
    public static class FinancialTransaction {
        private int day;
        private String type;
        private String description;
        private double amount;

        public FinancialTransaction(int day, String type, String description, double amount) {
            this.day = day;
            this.type = type;
            this.description = description;
            this.amount = amount;
        }

        public int getDay() {
            return day;
        }

        public String getType() {
            return type;
        }

        public String getDescription() {
            return description;
        }

        public double getAmount() {
            return amount;
        }
    }
}
