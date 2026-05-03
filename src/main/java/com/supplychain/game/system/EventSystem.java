package com.supplychain.game.system;

import com.supplychain.game.GameState;
import com.supplychain.game.model.Supplier;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class EventSystem {
    private GameState gameState;
    private Random random;
    
    private List<GameEvent> eventPool;

    public EventSystem(GameState gameState) {
        this.gameState = gameState;
        this.random = new Random();
        initializeEventPool();
    }
    
    private void initializeEventPool() {
        eventPool = new ArrayList<>();
        
        eventPool.add(new GameEvent("国际物流延迟", "全球航运拥堵，所有国际供应商交期增加3天", 
            this::applyGlobalShippingDelay, 0.15));
        
        eventPool.add(new GameEvent("汇率波动", "美元汇率上涨5%，进口成本增加", 
            this::applyExchangeRateShock, 0.12));
        
        eventPool.add(new GameEvent("供应商罢工", "某海外供应商工人罢工，可能影响交货", 
            this::triggerSupplierStrike, 0.1));
        
        eventPool.add(new GameEvent("原材料涨价", "核心原材料价格上涨10%", 
            this::applyMaterialPriceHike, 0.1));
        
        eventPool.add(new GameEvent("技术突破", "研发团队取得意外突破，进度加速", 
            this::applyTechBreakthrough, 0.08));
        
        eventPool.add(new GameEvent("认证加急通道", "监管机构开通绿色通道，认证时间缩短", 
            this::applyCertificationExpedite, 0.06));
        
        eventPool.add(new GameEvent("资金补助", "获得政府科技补助资金", 
            this::applyGovernmentGrant, 0.05));
        
        eventPool.add(new GameEvent("竞争对手断供", "主要竞争对手供应链出现问题，市场机会增加", 
            this::applyCompetitorDisruption, 0.05));
    }
    
    public void triggerRandomEvent() {
        for (GameEvent event : eventPool) {
            if (random.nextDouble() < event.getProbability()) {
                event.getAction().run();
                gameState.addEventLog("【事件】" + event.getName() + ": " + event.getDescription());
                break;
            }
        }
    }
    
    private void applyGlobalShippingDelay() {
        for (Supplier supplier : gameState.getSuppliers()) {
            if (!"中国".equals(supplier.getCountry())) {
                supplier.setLeadTimeDays(supplier.getLeadTimeDays() + 3);
            }
        }
    }
    
    private void applyExchangeRateShock() {
        for (Supplier supplier : gameState.getSuppliers()) {
            if (!"中国".equals(supplier.getCountry())) {
                supplier.setPriceMultiplier(supplier.getPriceMultiplier() * 1.05);
            }
        }
    }
    
    private void triggerSupplierStrike() {
        List<Supplier> internationalSuppliers = new ArrayList<>();
        for (Supplier supplier : gameState.getSuppliers()) {
            if (!"中国".equals(supplier.getCountry())) {
                internationalSuppliers.add(supplier);
            }
        }
        
        if (!internationalSuppliers.isEmpty()) {
            Supplier target = internationalSuppliers.get(random.nextInt(internationalSuppliers.size()));
            target.setDisrupted(true);
            target.setDisruptionDaysRemaining(14 + random.nextInt(21));
            gameState.addEventLog("供应商" + target.getName() + "遭遇罢工，预计影响" + target.getDisruptionDaysRemaining() + "天");
        }
    }
    
    private void applyMaterialPriceHike() {
        for (Supplier supplier : gameState.getSuppliers()) {
            supplier.setPriceMultiplier(supplier.getPriceMultiplier() * 1.1);
        }
    }
    
    private void applyTechBreakthrough() {
        gameState.getRndSystem().accelerateProgress(5);
    }
    
    private void applyCertificationExpedite() {
        gameState.getCertificationSystem().expediteCurrentCertification();
    }
    
    private void applyGovernmentGrant() {
        double grantAmount = 200000 + random.nextDouble() * 300000;
        gameState.setMoney(gameState.getMoney() + grantAmount);
        gameState.addEventLog(String.format("获得政府补助：%.0f元", grantAmount));
    }
    
    private void applyCompetitorDisruption() {
    }
    
    private static class GameEvent {
        private String name;
        private String description;
        private Runnable action;
        private double probability;

        public GameEvent(String name, String description, Runnable action, double probability) {
            this.name = name;
            this.description = description;
            this.action = action;
            this.probability = probability;
        }

        public String getName() {
            return name;
        }

        public String getDescription() {
            return description;
        }

        public Runnable getAction() {
            return action;
        }

        public double getProbability() {
            return probability;
        }
    }
}
