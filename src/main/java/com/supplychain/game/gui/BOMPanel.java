package com.supplychain.game.gui;

import com.supplychain.game.GameState;
import com.supplychain.game.model.BOMItem;
import com.supplychain.game.model.Supplier;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class BOMPanel extends JPanel {
    private GameState gameState;
    private MainFrame mainFrame;
    
    private JTable bomTable;
    private DefaultTableModel bomTableModel;
    
    private JComboBox<String> supplierCostComboBox;
    private JLabel totalCostLabel;
    private JLabel bomStatusLabel;
    private JTextArea costComparisonTextArea;

    public BOMPanel(GameState gameState, MainFrame mainFrame) {
        this.gameState = gameState;
        this.mainFrame = mainFrame;
        
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        initializeComponents();
        layoutComponents();
    }
    
    private void initializeComponents() {
        String[] bomColumns = {"元器件ID", "名称", "需求数量", "库存数量", "缺口", "基准单价", "状态"};
        bomTableModel = new DefaultTableModel(bomColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        bomTable = new JTable(bomTableModel);
        
        supplierCostComboBox = new JComboBox<>();
        supplierCostComboBox.addActionListener(e -> updateCostDisplay());
        
        totalCostLabel = new JLabel();
        totalCostLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 16));
        
        bomStatusLabel = new JLabel();
        bomStatusLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 14));
        
        costComparisonTextArea = new JTextArea();
        costComparisonTextArea.setEditable(false);
        costComparisonTextArea.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
        costComparisonTextArea.setLineWrap(true);
        costComparisonTextArea.setWrapStyleWord(true);
    }
    
    private void layoutComponents() {
        JSplitPane mainSplitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        mainSplitPane.setResizeWeight(0.65);
        
        JPanel leftPanel = new JPanel(new BorderLayout(5, 5));
        
        JScrollPane bomScrollPane = new JScrollPane(bomTable);
        bomScrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), 
            "BOM物料清单", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Microsoft YaHei", Font.BOLD, 12),
            new Color(70, 130, 180)
        ));
        
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        statusPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), 
            "BOM状态", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Microsoft YaHei", Font.BOLD, 12),
            new Color(60, 179, 113)
        ));
        
        statusPanel.add(new JLabel("配齐状态:"));
        statusPanel.add(bomStatusLabel);
        
        leftPanel.add(bomScrollPane, BorderLayout.CENTER);
        leftPanel.add(statusPanel, BorderLayout.SOUTH);
        
        JPanel rightPanel = new JPanel(new BorderLayout(5, 5));
        rightPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), 
            "成本分析", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Microsoft YaHei", Font.BOLD, 12),
            new Color(255, 140, 0)
        ));
        
        JPanel selectionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        selectionPanel.add(new JLabel("选择供应商:"));
        selectionPanel.add(supplierCostComboBox);
        
        JPanel costPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        costPanel.add(new JLabel("BOM总成本:"));
        costPanel.add(totalCostLabel);
        
        JScrollPane comparisonScrollPane = new JScrollPane(costComparisonTextArea);
        comparisonScrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), 
            "各供应商成本对比", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Microsoft YaHei", Font.PLAIN, 11),
            Color.GRAY
        ));
        
        rightPanel.add(selectionPanel, BorderLayout.NORTH);
        rightPanel.add(costPanel, BorderLayout.CENTER);
        rightPanel.add(comparisonScrollPane, BorderLayout.SOUTH);
        
        mainSplitPane.setLeftComponent(leftPanel);
        mainSplitPane.setRightComponent(rightPanel);
        
        add(mainSplitPane, BorderLayout.CENTER);
    }
    
    private void updateCostDisplay() {
        int supplierIndex = supplierCostComboBox.getSelectedIndex();
        if (supplierIndex < 0 || supplierIndex >= gameState.getSuppliers().size()) {
            return;
        }
        
        Supplier supplier = gameState.getSuppliers().get(supplierIndex);
        double totalCost = gameState.getBom().calculateTotalCost(supplier);
        
        totalCostLabel.setText(String.format("%,.0f 元", totalCost));
        
        if (supplier.isDisrupted()) {
            totalCostLabel.setForeground(Color.ORANGE);
        } else {
            totalCostLabel.setForeground(new Color(0, 128, 0));
        }
    }
    
    private void updateCostComparison() {
        StringBuilder sb = new StringBuilder();
        sb.append("各供应商BOM成本对比：\n\n");
        
        double minCost = Double.MAX_VALUE;
        String minSupplier = "";
        double maxCost = 0.0;
        String maxSupplier = "";
        
        for (Supplier supplier : gameState.getSuppliers()) {
            double cost = gameState.getBom().calculateTotalCost(supplier);
            int leadTime = supplier.getLeadTimeDays();
            double reliability = supplier.getReliability() * 100;
            String status = supplier.isDisrupted() ? " [中断]" : "";
            
            if (cost < minCost) {
                minCost = cost;
                minSupplier = supplier.getName();
            }
            if (cost > maxCost) {
                maxCost = cost;
                maxSupplier = supplier.getName();
            }
            
            sb.append(String.format("%s (%s)%s\n", supplier.getName(), supplier.getCountry(), status));
            sb.append(String.format("  成本: %, .0f 元\n", cost));
            sb.append(String.format("  交期: %d 天\n", leadTime));
            sb.append(String.format("  可靠性: %.1f%%\n", reliability));
            sb.append("\n");
        }
        
        sb.append("═══════════════════════════════════\n");
        sb.append("成本分析建议：\n");
        sb.append(String.format("  最低成本: %s (%,.0f元)\n", minSupplier, minCost));
        sb.append(String.format("  最高成本: %s (%,.0f元)\n", maxSupplier, maxCost));
        sb.append(String.format("  差价: %,.0f元 (%.1f%%)\n", 
            maxCost - minCost, 
            (maxCost - minCost) / minCost * 100));
        sb.append("\n");
        sb.append("提示：低价供应商可能存在品质和交期风险！\n");
        sb.append("建议根据项目进度灵活选择供应商组合。\n");
        
        costComparisonTextArea.setText(sb.toString());
        costComparisonTextArea.setCaretPosition(0);
    }
    
    public void updateDisplay() {
        bomTableModel.setRowCount(0);
        
        boolean allFulfilled = true;
        
        for (BOMItem item : gameState.getBom().getItems()) {
            com.supplychain.game.model.Component component = item.getComponent();
            int required = item.getQuantity();
            int inStock = gameState.getInventory().getQuantity(component);
            int gap = Math.max(0, required - inStock);
            
            String status;
            Color rowColor;
            
            if (inStock >= required) {
                status = "已满足 ✓";
            } else if (inStock > 0) {
                status = "部分满足";
                allFulfilled = false;
            } else {
                status = "缺货 ✗";
                allFulfilled = false;
            }
            
            Object[] row = {
                component.getId(),
                component.getName(),
                required,
                inStock,
                gap > 0 ? gap : "-",
                String.format("%,.0f 元", component.getBasePrice()),
                status
            };
            bomTableModel.addRow(row);
        }
        
        if (allFulfilled) {
            bomStatusLabel.setText("物料已配齐 ✓");
            bomStatusLabel.setForeground(new Color(0, 128, 0));
        } else {
            bomStatusLabel.setText("物料不足 ✗");
            bomStatusLabel.setForeground(new Color(255, 69, 0));
        }
        
        supplierCostComboBox.removeAllItems();
        for (Supplier supplier : gameState.getSuppliers()) {
            String status = supplier.isDisrupted() ? " [中断]" : "";
            supplierCostComboBox.addItem(supplier.getName() + " (" + supplier.getCountry() + ")" + status);
        }
        
        updateCostDisplay();
        updateCostComparison();
    }
}
