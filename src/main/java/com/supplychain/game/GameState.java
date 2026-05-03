package com.supplychain.game;

import com.supplychain.game.model.*;
import com.supplychain.game.system.*;

import java.util.ArrayList;
import java.util.List;

public class GameState {
    private double money;
    private int currentDay;
    private int maxDays;
    private boolean gameOver;
    private boolean victory;
    
    private List<Component> components;
    private List<Supplier> suppliers;
    private BOM bom;
    private Inventory inventory;
    private List<PurchaseOrder> purchaseOrders;
    
    private RnDSystem rndSystem;
    private CertificationSystem certificationSystem;
    private FinanceSystem financeSystem;
    private EventSystem eventSystem;
    private TimeSystem timeSystem;
    
    private List<String> eventLog;

    public GameState() {
        this.money = 5000000.0;
        this.currentDay = 1;
        this.maxDays = 730;
        this.gameOver = false;
        this.victory = false;
        
        this.components = new ArrayList<>();
        this.suppliers = new ArrayList<>();
        this.purchaseOrders = new ArrayList<>();
        this.eventLog = new ArrayList<>();
        
        this.inventory = new Inventory();
        this.financeSystem = new FinanceSystem(this);
        this.rndSystem = new RnDSystem(this);
        this.certificationSystem = new CertificationSystem(this);
        this.eventSystem = new EventSystem(this);
        this.timeSystem = new TimeSystem(this);
        
        initializeGame();
    }
    
    private void initializeGame() {
        createComponents();
        createSuppliers();
        createBOM();
        
        addEventLog("第1天：项目启动，目标：在730天内完成高端医疗器械研发和认证");
        addEventLog("初始资金：5,000,000元");
    }
    
    private void createComponents() {
        components.add(new Component("C001", "高端芯片组", "医疗级核心处理器，12核", "ACTIVE", 0.99999));
        components.add(new Component("C002", "精密传感器阵列", "多参数生理信号采集模块", "ACTIVE", 0.99995));
        components.add(new Component("C003", "高速通信模块", "5G医疗级数据传输模块", "ACTIVE", 0.9998));
        components.add(new Component("C004", "高精度电源管理", "医疗级稳压电源系统", "ACTIVE", 0.9999));
        components.add(new Component("C005", "医用显示器", "4K高清医用显示面板", "ACTIVE", 0.9997));
        components.add(new Component("C006", "机械臂组件", "精密手术机械臂关节", "ACTIVE", 0.99992));
        components.add(new Component("C007", "图像处理器", "AI辅助诊断专用GPU", "ACTIVE", 0.99985));
        components.add(new Component("C008", "存储模块", "医疗数据加密存储系统", "ACTIVE", 0.99993));
    }
    
    private void createSuppliers() {
        suppliers.add(new Supplier("S001", "TechGlobal Inc.", "美国", "行业领先，品质最优", 
                0.999, 1.5, 28, 60));
        
        suppliers.add(new Supplier("S002", "EuroMed Tech", "德国", "欧洲高端供应商，品质稳定", 
                0.995, 1.3, 21, 45));
        
        suppliers.add(new Supplier("S003", "AsiaPrecision", "日本", "亚洲精密制造，性价比高", 
                0.99, 1.1, 14, 35));
        
        suppliers.add(new Supplier("S004", "DomesticMed", "中国", "国内供应商，交期短，成本低", 
                0.98, 0.85, 7, 21));
        
        suppliers.add(new Supplier("S005", "BudgetComponents", "印度", "低成本供应商，品质风险较高", 
                0.92, 0.6, 10, 25));
    }
    
    private void createBOM() {
        bom = new BOM();
        bom.addItem(getComponentById("C001"), 2);
        bom.addItem(getComponentById("C002"), 4);
        bom.addItem(getComponentById("C003"), 2);
        bom.addItem(getComponentById("C004"), 3);
        bom.addItem(getComponentById("C005"), 2);
        bom.addItem(getComponentById("C006"), 6);
        bom.addItem(getComponentById("C007"), 1);
        bom.addItem(getComponentById("C008"), 2);
    }
    
    public Component getComponentById(String id) {
        return components.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
    
    public Supplier getSupplierById(String id) {
        return suppliers.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
    
    public void addEventLog(String message) {
        String logEntry = String.format("[第%d天] %s", currentDay, message);
        eventLog.add(0, logEntry);
        if (eventLog.size() > 100) {
            eventLog.remove(eventLog.size() - 1);
        }
    }
    
    public void advanceDay() {
        if (gameOver) return;
        
        currentDay++;
        timeSystem.processDay();
        
        checkGameStatus();
    }
    
    private void checkGameStatus() {
        if (money < 0) {
            gameOver = true;
            victory = false;
            addEventLog("资金链断裂！游戏结束！");
        } else if (currentDay >= maxDays) {
            gameOver = true;
            victory = false;
            addEventLog("时间耗尽！未能在期限内完成项目！");
        } else if (certificationSystem.isFullyCertified()) {
            gameOver = true;
            victory = true;
            addEventLog("恭喜！成功完成所有认证，产品可以投产！");
        }
    }
    
    public double getMoney() { return money; }
    public void setMoney(double money) { this.money = money; }
    
    public int getCurrentDay() { return currentDay; }
    public int getMaxDays() { return maxDays; }
    
    public boolean isGameOver() { return gameOver; }
    public boolean isVictory() { return victory; }
    
    public List<Component> getComponents() { return components; }
    public List<Supplier> getSuppliers() { return suppliers; }
    public BOM getBom() { return bom; }
    public Inventory getInventory() { return inventory; }
    public List<PurchaseOrder> getPurchaseOrders() { return purchaseOrders; }
    
    public RnDSystem getRndSystem() { return rndSystem; }
    public CertificationSystem getCertificationSystem() { return certificationSystem; }
    public FinanceSystem getFinanceSystem() { return financeSystem; }
    public EventSystem getEventSystem() { return eventSystem; }
    public TimeSystem getTimeSystem() { return timeSystem; }
    
    public List<String> getEventLog() { return eventLog; }
}