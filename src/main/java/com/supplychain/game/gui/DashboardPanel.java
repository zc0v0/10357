package com.supplychain.game.gui;

import com.supplychain.game.GameState;
import com.supplychain.game.model.PurchaseOrder;
import com.supplychain.game.model.Supplier;
import com.supplychain.game.system.FinanceSystem;
import com.supplychain.game.system.RnDSystem;
import com.supplychain.game.system.CertificationSystem;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class DashboardPanel extends JPanel {
    private GameState gameState;
    private MainFrame mainFrame;
    
    private JLabel rndProgressLabel;
    private JProgressBar rndProgressBar;
    private JLabel certProgressLabel;
    private JProgressBar certProgressBar;
    private JLabel inventoryStatusLabel;
    private JLabel pendingOrdersLabel;
    private JLabel supplierStatusLabel;
    private JTextArea summaryTextArea;

    public DashboardPanel(GameState gameState, MainFrame mainFrame) {
        this.gameState = gameState;
        this.mainFrame = mainFrame;
        
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        initializeComponents();
        layoutComponents();
    }
    
    private void initializeComponents() {
        rndProgressLabel = new JLabel();
        rndProgressLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 12));
        
        rndProgressBar = new JProgressBar(0, 100);
        rndProgressBar.setStringPainted(true);
        rndProgressBar.setPreferredSize(new Dimension(150, 30));
        
        certProgressLabel = new JLabel();
        certProgressLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 12));
        
        certProgressBar = new JProgressBar(0, 100);
        certProgressBar.setStringPainted(true);
        certProgressBar.setPreferredSize(new Dimension(150, 30));
        
        inventoryStatusLabel = new JLabel();
        inventoryStatusLabel.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
        
        pendingOrdersLabel = new JLabel();
        pendingOrdersLabel.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
        
        supplierStatusLabel = new JLabel();
        supplierStatusLabel.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
        
        summaryTextArea = new JTextArea();
        summaryTextArea.setEditable(false);
        summaryTextArea.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
        summaryTextArea.setLineWrap(true);
        summaryTextArea.setWrapStyleWord(true);
    }
    
    private void layoutComponents() {
        JPanel topPanel = new JPanel(new GridLayout(1, 3, 15, 0));
        
        JPanel rndPanel = new JPanel(new BorderLayout(5, 5));
        rndPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), 
            "研发进度", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Microsoft YaHei", Font.BOLD, 12),
            new Color(70, 130, 180)
        ));
        rndPanel.add(rndProgressLabel, BorderLayout.NORTH);
        rndPanel.add(rndProgressBar, BorderLayout.CENTER);
        
        JPanel certPanel = new JPanel(new BorderLayout(5, 5));
        certPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), 
            "认证进度", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Microsoft YaHei", Font.BOLD, 12),
            new Color(60, 179, 113)
        ));
        certPanel.add(certProgressLabel, BorderLayout.NORTH);
        certPanel.add(certProgressBar, BorderLayout.CENTER);
        
        JPanel statusPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        statusPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), 
            "关键状态", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Microsoft YaHei", Font.BOLD, 12),
            new Color(255, 140, 0)
        ));
        statusPanel.add(inventoryStatusLabel);
        statusPanel.add(pendingOrdersLabel);
        statusPanel.add(supplierStatusLabel);
        
        topPanel.add(rndPanel);
        topPanel.add(certPanel);
        topPanel.add(statusPanel);
        
        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));
        centerPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), 
            "项目概览", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Microsoft YaHei", Font.BOLD, 12),
            Color.GRAY
        ));
        
        JScrollPane summaryScrollPane = new JScrollPane(summaryTextArea);
        summaryScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        centerPanel.add(summaryScrollPane, BorderLayout.CENTER);
        
        JPanel bottomPanel = createQuickActionsPanel();
        
        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }
    
    private JPanel createQuickActionsPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), 
            "快捷操作", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Microsoft YaHei", Font.BOLD, 12),
            new Color(128, 0, 128)
        ));
        
        JButton procureButton = new JButton("进入采购系统");
        procureButton.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
        procureButton.addActionListener(e -> mainFrame.getContentPane().validate());
        
        JButton bomButton = new JButton("查看BOM清单");
        bomButton.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
        
        JButton inventoryButton = new JButton("查看库存");
        inventoryButton.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
        
        panel.add(procureButton);
        panel.add(bomButton);
        panel.add(inventoryButton);
        
        return panel;
    }
    
    public void updateDisplay() {
        RnDSystem rndSystem = gameState.getRndSystem();
        double rndProgress = rndSystem.getOverallProgressPercentage();
        
        if (rndSystem.isAllStagesComplete()) {
            rndProgressLabel.setText("研发完成！");
            rndProgressLabel.setForeground(new Color(0, 128, 0));
        } else if (rndSystem.isRndInProgress()) {
            RnDSystem.RnDStage currentStage = rndSystem.getCurrentStage();
            if (currentStage != null) {
                rndProgressLabel.setText("当前阶段: " + currentStage.getName() + " (进行中)");
            }
            rndProgressLabel.setForeground(new Color(70, 130, 180));
        } else {
            RnDSystem.RnDStage currentStage = rndSystem.getCurrentStage();
            if (currentStage != null) {
                rndProgressLabel.setText("当前阶段: " + currentStage.getName() + " (待开始)");
            }
            rndProgressLabel.setForeground(Color.GRAY);
        }
        
        rndProgressBar.setValue((int) Math.round(rndProgress));
        rndProgressBar.setString(String.format("%.1f%%", rndProgress));
        
        CertificationSystem certSystem = gameState.getCertificationSystem();
        double certProgress = certSystem.getOverallProgressPercentage();
        
        if (certSystem.isFullyCertified()) {
            certProgressLabel.setText("全部认证完成！");
            certProgressLabel.setForeground(new Color(0, 128, 0));
        } else if (certSystem.isCertificationInProgress()) {
            CertificationSystem.CertificationStage currentStage = certSystem.getCurrentStage();
            if (currentStage != null) {
                certProgressLabel.setText("当前认证: " + currentStage.getName() + " (进行中)");
            }
            certProgressLabel.setForeground(new Color(60, 179, 113));
        } else if (!rndSystem.isAllStagesComplete()) {
            certProgressLabel.setText("需先完成全部研发");
            certProgressLabel.setForeground(Color.GRAY);
        } else {
            CertificationSystem.CertificationStage currentStage = certSystem.getCurrentStage();
            if (currentStage != null) {
                certProgressLabel.setText("下一认证: " + currentStage.getName() + " (待开始)");
            }
            certProgressLabel.setForeground(new Color(255, 140, 0));
        }
        
        certProgressBar.setValue((int) Math.round(certProgress));
        certProgressBar.setString(String.format("%.1f%%", certProgress));
        
        boolean bomFulfilled = gameState.getBom().isFulfilledByInventory(gameState.getInventory());
        if (bomFulfilled) {
            inventoryStatusLabel.setText("BOM状态: 已配齐 ✓");
            inventoryStatusLabel.setForeground(new Color(0, 128, 0));
        } else {
            inventoryStatusLabel.setText("BOM状态: 物料不足 ✗");
            inventoryStatusLabel.setForeground(new Color(255, 69, 0));
        }
        
        long pendingCount = gameState.getPurchaseOrders().stream()
            .filter(o -> "PENDING".equals(o.getStatus()))
            .count();
        pendingOrdersLabel.setText("待到货订单: " + pendingCount + " 个");
        
        long disruptedCount = gameState.getSuppliers().stream()
            .filter(Supplier::isDisrupted)
            .count();
        if (disruptedCount > 0) {
            supplierStatusLabel.setText("供应商状态: " + disruptedCount + " 家中断 ⚠");
            supplierStatusLabel.setForeground(Color.RED);
        } else {
            supplierStatusLabel.setText("供应商状态: 全部正常 ✓");
            supplierStatusLabel.setForeground(new Color(0, 128, 0));
        }
        
        updateSummaryText();
    }
    
    private void updateSummaryText() {
        StringBuilder sb = new StringBuilder();
        
        sb.append("═══════════════════════════════════════════════════════════\n");
        sb.append("                        项目状态概览\n");
        sb.append("═══════════════════════════════════════════════════════════\n\n");
        
        sb.append("【项目目标】在730天内完成高端医疗器械的研发和医疗认证\n\n");
        
        sb.append("【项目进度】\n");
        sb.append("  时间进度: ").append(gameState.getCurrentDay()).append(" / ").append(gameState.getMaxDays()).append(" 天 (")
          .append(String.format("%.1f", (double) gameState.getCurrentDay() / gameState.getMaxDays() * 100)).append("%)\n");
        
        double totalProgress = (gameState.getRndSystem().getOverallProgressPercentage() + 
                                 gameState.getCertificationSystem().getOverallProgressPercentage()) / 2;
        sb.append("  任务进度: ").append(String.format("%.1f", totalProgress)).append("%\n\n");
        
        sb.append("【财务状况】\n");
        sb.append("  当前资金: ").append(String.format("%,.0f", gameState.getMoney())).append(" 元\n");
        sb.append("  每日消耗: ").append(String.format("%,.0f", gameState.getFinanceSystem().calculateBurnRate())).append(" 元/天\n");
        
        int daysRemaining = gameState.getFinanceSystem().getDaysUntilInsolvency();
        if (daysRemaining == Integer.MAX_VALUE) {
            sb.append("  资金状况: 资金充足\n");
        } else {
            sb.append("  剩余资金可用: 约 ").append(daysRemaining).append(" 天\n");
        }
        sb.append("\n");
        
        sb.append("【研发阶段】\n");
        RnDSystem rndSystem = gameState.getRndSystem();
        for (int i = 0; i < rndSystem.getStages().size(); i++) {
            RnDSystem.RnDStage stage = rndSystem.getStages().get(i);
            String status;
            if (i < rndSystem.getCurrentStageIndex()) {
                status = "✓ 已完成";
            } else if (i == rndSystem.getCurrentStageIndex() && rndSystem.isRndInProgress()) {
                status = "● 进行中 (" + rndSystem.getCurrentProgress() + "/" + stage.getTotalDays() + "天)";
            } else if (i == rndSystem.getCurrentStageIndex()) {
                status = "○ 待开始";
            } else {
                status = "□ 未解锁";
            }
            sb.append("  ").append(stage.getName()).append(": ").append(status).append("\n");
        }
        sb.append("\n");
        
        sb.append("【认证阶段】\n");
        CertificationSystem certSystem = gameState.getCertificationSystem();
        if (!rndSystem.isAllStagesComplete()) {
            sb.append("  需先完成全部研发阶段\n");
        } else {
            for (int i = 0; i < certSystem.getStages().size(); i++) {
                CertificationSystem.CertificationStage stage = certSystem.getStages().get(i);
                String status;
                if (i < certSystem.getCurrentStageIndex()) {
                    status = "✓ 已完成";
                } else if (i == certSystem.getCurrentStageIndex() && certSystem.isCertificationInProgress()) {
                    status = "● 进行中 (" + certSystem.getCurrentProgress() + "/" + stage.getTotalDays() + "天)";
                } else if (i == certSystem.getCurrentStageIndex()) {
                    status = "○ 待开始 (费用: " + String.format("%,.0f", stage.getApplicationFee()) + "元)";
                } else {
                    status = "□ 未解锁";
                }
                sb.append("  ").append(stage.getName()).append(": ").append(status).append("\n");
            }
        }
        sb.append("\n");
        
        sb.append("【供应链状态】\n");
        sb.append("  待到货订单: ").append(gameState.getPurchaseOrders().stream()
            .filter(o -> "PENDING".equals(o.getStatus())).count()).append(" 个\n");
        sb.append("  库存总价值: ").append(String.format("%,.0f", gameState.getInventory().getTotalInventoryValue())).append(" 元\n");
        sb.append("  BOM配齐状态: ").append(gameState.getBom().isFulfilledByInventory(gameState.getInventory()) ? "已配齐" : "未配齐").append("\n");
        
        long disrupted = gameState.getSuppliers().stream().filter(Supplier::isDisrupted).count();
        if (disrupted > 0) {
            sb.append("  ⚠ 中断供应商: ").append(disrupted).append(" 家\n");
        }
        
        sb.append("\n═══════════════════════════════════════════════════════════\n");
        sb.append("【游戏提示】\n");
        sb.append("  1. 平衡成本与交期：选择不同供应商有不同的价格、交期和可靠性\n");
        sb.append("  2. 注意资金链：每日运营成本 + 研发/认证成本可能耗尽资金\n");
        sb.append("  3. 提前备货：关键元器件可能面临断供风险\n");
        sb.append("  4. 品质风险：低价供应商可能存在品质问题\n");
        sb.append("  5. 时间紧迫：只有730天完成所有认证！\n");
        
        summaryTextArea.setText(sb.toString());
        summaryTextArea.setCaretPosition(0);
    }
}
