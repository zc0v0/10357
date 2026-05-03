package com.supplychain.game.gui;

import com.supplychain.game.GameState;
import com.supplychain.game.model.Component;
import com.supplychain.game.model.PurchaseOrder;
import com.supplychain.game.model.Supplier;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ProcurementPanel extends JPanel {
    private GameState gameState;
    private MainFrame mainFrame;
    
    private JTable componentsTable;
    private DefaultTableModel componentsTableModel;
    
    private JTable suppliersTable;
    private DefaultTableModel suppliersTableModel;
    
    private JTable pendingOrdersTable;
    private DefaultTableModel pendingOrdersTableModel;
    
    private JComboBox<String> componentComboBox;
    private JComboBox<String> supplierComboBox;
    private JSpinner quantitySpinner;
    private JLabel priceLabel;
    private JLabel leadTimeLabel;
    private JLabel totalCostLabel;

    public ProcurementPanel(GameState gameState, MainFrame mainFrame) {
        this.gameState = gameState;
        this.mainFrame = mainFrame;
        
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        initializeComponents();
        layoutComponents();
    }
    
    private void initializeComponents() {
        String[] componentColumns = {"元器件ID", "名称", "描述", "基准价格", "可靠性"};
        componentsTableModel = new DefaultTableModel(componentColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        componentsTable = new JTable(componentsTableModel);
        componentsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        componentsTable.getSelectionModel().addListSelectionListener(e -> updateSupplierTable());
        
        String[] supplierColumns = {"供应商ID", "名称", "国家", "价格倍率", "交期(天)", "可靠性", "状态"};
        suppliersTableModel = new DefaultTableModel(supplierColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        suppliersTable = new JTable(suppliersTableModel);
        suppliersTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        String[] orderColumns = {"订单ID", "元器件", "供应商", "数量", "单价", "总价", "下单日期", "预计到货", "状态"};
        pendingOrdersTableModel = new DefaultTableModel(orderColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        pendingOrdersTable = new JTable(pendingOrdersTableModel);
        
        componentComboBox = new JComboBox<>();
        supplierComboBox = new JComboBox<>();
        
        SpinnerNumberModel quantityModel = new SpinnerNumberModel(1, 1, 100, 1);
        quantitySpinner = new JSpinner(quantityModel);
        
        priceLabel = new JLabel();
        priceLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 12));
        
        leadTimeLabel = new JLabel();
        leadTimeLabel.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
        
        totalCostLabel = new JLabel();
        totalCostLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 14));
        
        componentComboBox.addActionListener(e -> updatePricingInfo());
        supplierComboBox.addActionListener(e -> updatePricingInfo());
        quantitySpinner.addChangeListener(e -> updatePricingInfo());
    }
    
    private void layoutComponents() {
        JSplitPane mainSplitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        mainSplitPane.setResizeWeight(0.6);
        
        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        
        JSplitPane tablesSplitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        tablesSplitPane.setResizeWeight(0.5);
        
        JScrollPane componentsScrollPane = new JScrollPane(componentsTable);
        componentsScrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), 
            "元器件列表", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Microsoft YaHei", Font.BOLD, 12),
            new Color(70, 130, 180)
        ));
        
        JScrollPane suppliersScrollPane = new JScrollPane(suppliersTable);
        suppliersScrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), 
            "可选供应商", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Microsoft YaHei", Font.BOLD, 12),
            new Color(60, 179, 113)
        ));
        
        tablesSplitPane.setLeftComponent(componentsScrollPane);
        tablesSplitPane.setRightComponent(suppliersScrollPane);
        
        JPanel orderPanel = createOrderPanel();
        
        topPanel.add(tablesSplitPane, BorderLayout.CENTER);
        topPanel.add(orderPanel, BorderLayout.SOUTH);
        
        JScrollPane ordersScrollPane = new JScrollPane(pendingOrdersTable);
        ordersScrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), 
            "待到货订单", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Microsoft YaHei", Font.BOLD, 12),
            new Color(255, 140, 0)
        ));
        
        mainSplitPane.setTopComponent(topPanel);
        mainSplitPane.setBottomComponent(ordersScrollPane);
        
        add(mainSplitPane, BorderLayout.CENTER);
    }
    
    private JPanel createOrderPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), 
            "下达采购订单", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Microsoft YaHei", Font.BOLD, 12),
            new Color(128, 0, 128)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        int gridy = 0;
        
        gbc.gridx = 0;
        gbc.gridy = gridy;
        panel.add(new JLabel("元器件:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.3;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(componentComboBox, gbc);
        
        gbc.gridx = 2;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("供应商:"), gbc);
        
        gbc.gridx = 3;
        gbc.weightx = 0.3;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(supplierComboBox, gbc);
        
        gbc.gridx = 4;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("数量:"), gbc);
        
        gbc.gridx = 5;
        gbc.weightx = 0.1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(quantitySpinner, gbc);
        
        gridy++;
        
        gbc.gridx = 0;
        gbc.gridy = gridy;
        gbc.gridwidth = 2;
        panel.add(new JLabel("单价:"), gbc);
        
        gbc.gridx = 2;
        panel.add(priceLabel, gbc);
        
        gbc.gridx = 4;
        gbc.gridwidth = 1;
        panel.add(new JLabel("交期:"), gbc);
        
        gbc.gridx = 5;
        panel.add(leadTimeLabel, gbc);
        
        gridy++;
        
        gbc.gridx = 0;
        gbc.gridy = gridy;
        gbc.gridwidth = 2;
        panel.add(new JLabel("总金额:"), gbc);
        
        gbc.gridx = 2;
        gbc.gridwidth = 3;
        panel.add(totalCostLabel, gbc);
        
        JButton placeOrderButton = new JButton("下单采购");
        placeOrderButton.setFont(new Font("Microsoft YaHei", Font.BOLD, 12));
        placeOrderButton.setBackground(new Color(70, 130, 180));
        placeOrderButton.setForeground(Color.WHITE);
        placeOrderButton.setFocusPainted(false);
        placeOrderButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                placeOrder();
            }
        });
        
        gbc.gridx = 5;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(placeOrderButton, gbc);
        
        return panel;
    }
    
    private void updateSupplierTable() {
        int selectedRow = componentsTable.getSelectedRow();
        if (selectedRow < 0) return;
        
        suppliersTableModel.setRowCount(0);
        
        for (Supplier supplier : gameState.getSuppliers()) {
            Object[] row = {
                supplier.getId(),
                supplier.getName(),
                supplier.getCountry(),
                String.format("%.2fx", supplier.getPriceMultiplier()),
                supplier.getLeadTimeDays(),
                String.format("%.1f%%", supplier.getReliability() * 100),
                supplier.isDisrupted() ? "中断" : "正常"
            };
            suppliersTableModel.addRow(row);
        }
        
        for (int i = 0; i < suppliersTable.getRowCount(); i++) {
            String status = (String) suppliersTableModel.getValueAt(i, 6);
            if ("中断".equals(status)) {
                suppliersTable.setSelectionBackground(new Color(255, 200, 200));
            }
        }
    }
    
    private void updatePricingInfo() {
        int componentIndex = componentComboBox.getSelectedIndex();
        int supplierIndex = supplierComboBox.getSelectedIndex();
        
        if (componentIndex < 0 || supplierIndex < 0) {
            priceLabel.setText("-");
            leadTimeLabel.setText("-");
            totalCostLabel.setText("-");
            return;
        }
        
        Component component = gameState.getComponents().get(componentIndex);
        Supplier supplier = gameState.getSuppliers().get(supplierIndex);
        int quantity = (Integer) quantitySpinner.getValue();
        
        double unitPrice = component.getPriceForSupplier(supplier);
        int leadTime = component.getLeadTimeForSupplier(supplier);
        double total = unitPrice * quantity;
        
        priceLabel.setText(String.format("%,.0f 元", unitPrice));
        
        if (supplier.isDisrupted()) {
            leadTimeLabel.setText(leadTime + " 天 (当前中断)");
            leadTimeLabel.setForeground(Color.RED);
        } else {
            leadTimeLabel.setText(leadTime + " 天");
            leadTimeLabel.setForeground(Color.BLACK);
        }
        
        if (gameState.getMoney() < total) {
            totalCostLabel.setText(String.format("%,.0f 元 (资金不足!)", total));
            totalCostLabel.setForeground(Color.RED);
        } else {
            totalCostLabel.setText(String.format("%,.0f 元", total));
            totalCostLabel.setForeground(new Color(0, 128, 0));
        }
    }
    
    private void placeOrder() {
        int componentIndex = componentComboBox.getSelectedIndex();
        int supplierIndex = supplierComboBox.getSelectedIndex();
        
        if (componentIndex < 0 || supplierIndex < 0) {
            JOptionPane.showMessageDialog(this, "请选择元器件和供应商", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Component component = gameState.getComponents().get(componentIndex);
        Supplier supplier = gameState.getSuppliers().get(supplierIndex);
        int quantity = (Integer) quantitySpinner.getValue();
        
        PurchaseOrder order = new PurchaseOrder(component, supplier, quantity, gameState.getCurrentDay());
        
        if (!gameState.getFinanceSystem().canPlaceOrder(order)) {
            JOptionPane.showMessageDialog(this, "资金不足，无法下单！", "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String supplierStatus = supplier.isDisrupted() ? "该供应商当前处于中断状态，交期可能延迟。" : "";
        String reliability = String.format("%.1f%%", supplier.getReliability() * 100);
        String qualityWarning = supplier.getReliability() < 0.95 ? 
            "警告：该供应商可靠性较低(" + reliability + ")，可能存在品质问题或交货延迟风险。" : "";
        
        String message = String.format(
            "确认下单？\n\n" +
            "元器件: %s\n" +
            "供应商: %s (%s)\n" +
            "数量: %d\n" +
            "单价: %,.0f 元\n" +
            "总价: %,.0f 元\n" +
            "预计交期: %d 天\n" +
            "供应商可靠性: %s\n\n%s%s",
            component.getName(),
            supplier.getName(),
            supplier.getCountry(),
            quantity,
            order.getUnitPrice(),
            order.getTotalAmount(),
            order.getEstimatedDeliveryDay() - gameState.getCurrentDay(),
            reliability,
            supplierStatus,
            qualityWarning
        );
        
        int result = JOptionPane.showConfirmDialog(this, message, "确认订单", 
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        
        if (result == JOptionPane.YES_OPTION) {
            gameState.getFinanceSystem().placeOrder(order);
            mainFrame.updateDisplay();
            JOptionPane.showMessageDialog(this, "订单已下达！", "成功", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    public void updateDisplay() {
        componentsTableModel.setRowCount(0);
        for (Component component : gameState.getComponents()) {
            int stock = gameState.getInventory().getQuantity(component);
            Object[] row = {
                component.getId(),
                component.getName(),
                component.getDescription(),
                String.format("%,.0f 元", component.getBasePrice()),
                String.format("%.5f", component.getReliability())
            };
            componentsTableModel.addRow(row);
        }
        
        componentComboBox.removeAllItems();
        for (Component component : gameState.getComponents()) {
            componentComboBox.addItem(component.getId() + " - " + component.getName());
        }
        
        supplierComboBox.removeAllItems();
        for (Supplier supplier : gameState.getSuppliers()) {
            String status = supplier.isDisrupted() ? " [中断]" : "";
            supplierComboBox.addItem(supplier.getName() + " (" + supplier.getCountry() + ")" + status);
        }
        
        pendingOrdersTableModel.setRowCount(0);
        for (PurchaseOrder order : gameState.getPurchaseOrders()) {
            Object[] row = {
                order.getId(),
                order.getComponent().getName(),
                order.getSupplier().getName(),
                order.getQuantity(),
                String.format("%,.0f", order.getUnitPrice()),
                String.format("%,.0f", order.getTotalAmount()),
                order.getOrderDay(),
                order.getEstimatedDeliveryDay(),
                order.getStatus()
            };
            pendingOrdersTableModel.addRow(row);
        }
        
        updatePricingInfo();
    }
}
