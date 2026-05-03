package com.supplychain.game.gui;

import com.supplychain.game.GameState;
import com.supplychain.game.model.PurchaseOrder;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class InventoryPanel extends JPanel {
    private GameState gameState;
    private MainFrame mainFrame;
    
    private JTable inventoryTable;
    private DefaultTableModel inventoryTableModel;
    
    private JTable pendingOrdersTable;
    private DefaultTableModel pendingOrdersTableModel;
    
    private JLabel totalValueLabel;
    private JLabel totalItemsLabel;
    private JLabel bomFulfillmentLabel;

    public InventoryPanel(GameState gameState, MainFrame mainFrame) {
        this.gameState = gameState;
        this.mainFrame = mainFrame;
        
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        initializeComponents();
        layoutComponents();
    }
    
    private void initializeComponents() {
        String[] inventoryColumns = {"元器件ID", "名称", "库存数量", "采购来源", "基准单价", "库存价值"};
        inventoryTableModel = new DefaultTableModel(inventoryColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        inventoryTable = new JTable(inventoryTableModel);
        
        String[] orderColumns = {"元器件", "供应商", "数量", "单价", "总价", "下单日期", "预计到货", "剩余天数", "状态"};
        pendingOrdersTableModel = new DefaultTableModel(orderColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        pendingOrdersTable = new JTable(pendingOrdersTableModel);
        
        totalValueLabel = new JLabel();
        totalValueLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 14));
        
        totalItemsLabel = new JLabel();
        totalItemsLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 14));
        
        bomFulfillmentLabel = new JLabel();
        bomFulfillmentLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 14));
    }
    
    private void layoutComponents() {
        JSplitPane mainSplitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        mainSplitPane.setResizeWeight(0.6);
        
        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        
        JScrollPane inventoryScrollPane = new JScrollPane(inventoryTable);
        inventoryScrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), 
            "库存清单", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Microsoft YaHei", Font.BOLD, 12),
            new Color(70, 130, 180)
        ));
        
        JPanel inventoryStatusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 30, 10));
        inventoryStatusPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), 
            "库存统计", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Microsoft YaHei", Font.BOLD, 12),
            new Color(60, 179, 113)
        ));
        
        inventoryStatusPanel.add(new JLabel("库存总价值:"));
        inventoryStatusPanel.add(totalValueLabel);
        
        inventoryStatusPanel.add(Box.createHorizontalStrut(20));
        inventoryStatusPanel.add(new JLabel("物料种类:"));
        inventoryStatusPanel.add(totalItemsLabel);
        
        inventoryStatusPanel.add(Box.createHorizontalStrut(20));
        inventoryStatusPanel.add(new JLabel("BOM配齐状态:"));
        inventoryStatusPanel.add(bomFulfillmentLabel);
        
        topPanel.add(inventoryScrollPane, BorderLayout.CENTER);
        topPanel.add(inventoryStatusPanel, BorderLayout.SOUTH);
        
        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));
        
        JScrollPane ordersScrollPane = new JScrollPane(pendingOrdersTable);
        ordersScrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), 
            "待到货订单", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Microsoft YaHei", Font.BOLD, 12),
            new Color(255, 140, 0)
        ));
        
        bottomPanel.add(ordersScrollPane, BorderLayout.CENTER);
        
        mainSplitPane.setTopComponent(topPanel);
        mainSplitPane.setBottomComponent(bottomPanel);
        
        add(mainSplitPane, BorderLayout.CENTER);
    }
    
    public void updateDisplay() {
        inventoryTableModel.setRowCount(0);
        double totalValue = 0.0;
        
        for (com.supplychain.game.model.Component component : gameState.getComponents()) {
            int quantity = gameState.getInventory().getQuantity(component);
            if (quantity > 0) {
                double value = component.getBasePrice() * quantity;
                totalValue += value;
                
                Object[] row = {
                    component.getId(),
                    component.getName(),
                    quantity,
                    "-",
                    String.format("%,.0f 元", component.getBasePrice()),
                    String.format("%,.0f 元", value)
                };
                inventoryTableModel.addRow(row);
            }
        }
        
        totalValueLabel.setText(String.format("%,.0f 元", totalValue));
        totalItemsLabel.setText(String.valueOf(gameState.getInventory().getItems().size()));
        
        boolean bomFulfilled = gameState.getBom().isFulfilledByInventory(gameState.getInventory());
        if (bomFulfilled) {
            bomFulfillmentLabel.setText("已配齐 ✓");
            bomFulfillmentLabel.setForeground(new Color(0, 128, 0));
        } else {
            bomFulfillmentLabel.setText("未配齐 ✗");
            bomFulfillmentLabel.setForeground(new Color(255, 69, 0));
        }
        
        pendingOrdersTableModel.setRowCount(0);
        int currentDay = gameState.getCurrentDay();
        
        for (PurchaseOrder order : gameState.getPurchaseOrders()) {
            if ("PENDING".equals(order.getStatus())) {
                String status;
                Color statusColor;
                
                if (order.isDelayed(currentDay)) {
                    status = "已延迟";
                } else if (order.getDaysRemaining(currentDay) <= 3) {
                    status = "即将到货";
                } else {
                    status = "运输中";
                }
                
                Object[] row = {
                    order.getComponent().getName(),
                    order.getSupplier().getName(),
                    order.getQuantity(),
                    String.format("%,.0f", order.getUnitPrice()),
                    String.format("%,.0f", order.getTotalAmount()),
                    order.getOrderDay(),
                    order.getEstimatedDeliveryDay(),
                    order.getDaysRemaining(currentDay),
                    status
                };
                pendingOrdersTableModel.addRow(row);
            }
        }
    }
}
