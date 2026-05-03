package com.supplychain.game.gui;

import com.supplychain.game.GameState;
import com.supplychain.game.system.RnDSystem;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RnDPanel extends JPanel {
    private GameState gameState;
    private MainFrame mainFrame;
    
    private JProgressBar overallProgressBar;
    private JProgressBar currentStageProgressBar;
    private JLabel currentStageLabel;
    private JLabel statusLabel;
    private JLabel dailyCostLabel;
    private JTextArea stagesTextArea;
    private JButton startStageButton;

    public RnDPanel(GameState gameState, MainFrame mainFrame) {
        this.gameState = gameState;
        this.mainFrame = mainFrame;
        
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        initializeComponents();
        layoutComponents();
    }
    
    private void initializeComponents() {
        overallProgressBar = new JProgressBar(0, 100);
        overallProgressBar.setStringPainted(true);
        overallProgressBar.setPreferredSize(new Dimension(300, 30));
        
        currentStageProgressBar = new JProgressBar(0, 100);
        currentStageProgressBar.setStringPainted(true);
        currentStageProgressBar.setPreferredSize(new Dimension(300, 30));
        
        currentStageLabel = new JLabel();
        currentStageLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 14));
        
        statusLabel = new JLabel();
        statusLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 12));
        
        dailyCostLabel = new JLabel();
        dailyCostLabel.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
        
        stagesTextArea = new JTextArea();
        stagesTextArea.setEditable(false);
        stagesTextArea.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
        stagesTextArea.setLineWrap(true);
        stagesTextArea.setWrapStyleWord(true);
        
        startStageButton = new JButton("开始当前阶段");
        startStageButton.setFont(new Font("Microsoft YaHei", Font.BOLD, 12));
        startStageButton.setBackground(new Color(70, 130, 180));
        startStageButton.setForeground(Color.WHITE);
        startStageButton.setFocusPainted(false);
        startStageButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startCurrentStage();
            }
        });
    }
    
    private void layoutComponents() {
        JPanel topPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        topPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), 
            "研发进度概览", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Microsoft YaHei", Font.BOLD, 12),
            new Color(70, 130, 180)
        ));
        
        JPanel overallPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        overallPanel.add(new JLabel("整体研发进度:"));
        overallPanel.add(overallProgressBar);
        
        JPanel currentPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        currentPanel.add(new JLabel("当前阶段进度:"));
        currentPanel.add(currentStageProgressBar);
        
        topPanel.add(overallPanel);
        topPanel.add(currentPanel);
        
        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));
        
        JPanel infoPanel = new JPanel(new GridBagLayout());
        infoPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), 
            "当前阶段信息", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Microsoft YaHei", Font.BOLD, 12),
            new Color(60, 179, 113)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        int gridy = 0;
        
        gbc.gridx = 0;
        gbc.gridy = gridy;
        infoPanel.add(new JLabel("当前阶段:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        infoPanel.add(currentStageLabel, gbc);
        
        gridy++;
        
        gbc.gridx = 0;
        gbc.gridy = gridy;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        infoPanel.add(new JLabel("阶段状态:"), gbc);
        
        gbc.gridx = 1;
        infoPanel.add(statusLabel, gbc);
        
        gridy++;
        
        gbc.gridx = 0;
        gbc.gridy = gridy;
        infoPanel.add(new JLabel("研发日成本:"), gbc);
        
        gbc.gridx = 1;
        infoPanel.add(dailyCostLabel, gbc);
        
        gridy++;
        
        gbc.gridx = 0;
        gbc.gridy = gridy;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        infoPanel.add(startStageButton, gbc);
        
        JScrollPane stagesScrollPane = new JScrollPane(stagesTextArea);
        stagesScrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), 
            "研发阶段详情", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Microsoft YaHei", Font.BOLD, 12),
            new Color(255, 140, 0)
        ));
        
        centerPanel.add(infoPanel, BorderLayout.NORTH);
        centerPanel.add(stagesScrollPane, BorderLayout.CENTER);
        
        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
    }
    
    private void startCurrentStage() {
        RnDSystem rndSystem = gameState.getRndSystem();
        
        if (rndSystem.isAllStagesComplete()) {
            JOptionPane.showMessageDialog(this, "所有研发阶段已完成！", "提示", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        if (rndSystem.isRndInProgress()) {
            JOptionPane.showMessageDialog(this, "当前阶段正在进行中！", "提示", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        if (!rndSystem.canStartStage()) {
            RnDSystem.RnDStage currentStage = rndSystem.getCurrentStage();
            if (currentStage != null && "原型制造".equals(currentStage.getName())) {
                JOptionPane.showMessageDialog(this, 
                    "原型制造阶段需要BOM物料齐全！\n请先采购所有所需元器件。", 
                    "无法开始", 
                    JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "无法开始当前阶段！", "错误", JOptionPane.ERROR_MESSAGE);
            }
            return;
        }
        
        double dailyCost = rndSystem.getDailyCost();
        RnDSystem.RnDStage currentStage = rndSystem.getCurrentStage();
        
        String message = String.format(
            "确认开始研发阶段？\n\n" +
            "阶段: %s\n" +
            "预计天数: %d 天\n" +
            "每日成本: %,.0f 元\n" +
            "预计总成本: %,.0f 元\n\n" +
            "注意：一旦开始将持续消耗资金，直到完成或资金耗尽。",
            currentStage.getName(),
            currentStage.getTotalDays(),
            dailyCost,
            dailyCost * currentStage.getTotalDays()
        );
        
        int result = JOptionPane.showConfirmDialog(this, message, "确认开始", 
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        
        if (result == JOptionPane.YES_OPTION) {
            rndSystem.startCurrentStage();
            mainFrame.updateDisplay();
        }
    }
    
    public void updateDisplay() {
        RnDSystem rndSystem = gameState.getRndSystem();
        
        double overallProgress = rndSystem.getOverallProgressPercentage();
        overallProgressBar.setValue((int) Math.round(overallProgress));
        overallProgressBar.setString(String.format("%.1f%%", overallProgress));
        
        double currentProgress = rndSystem.getProgressPercentage();
        currentStageProgressBar.setValue((int) Math.round(currentProgress));
        currentStageProgressBar.setString(String.format("%.1f%%", currentProgress));
        
        if (rndSystem.isAllStagesComplete()) {
            currentStageLabel.setText("全部研发完成！");
            currentStageLabel.setForeground(new Color(0, 128, 0));
            
            statusLabel.setText("已完成");
            statusLabel.setForeground(new Color(0, 128, 0));
            
            startStageButton.setEnabled(false);
            startStageButton.setText("全部完成");
        } else {
            RnDSystem.RnDStage currentStage = rndSystem.getCurrentStage();
            if (currentStage != null) {
                currentStageLabel.setText(currentStage.getName());
                
                if (rndSystem.isRndInProgress()) {
                    statusLabel.setText("进行中 (" + rndSystem.getCurrentProgress() + "/" + currentStage.getTotalDays() + "天)");
                    statusLabel.setForeground(new Color(70, 130, 180));
                    
                    startStageButton.setEnabled(false);
                    startStageButton.setText("进行中...");
                } else {
                    if (rndSystem.canStartStage()) {
                        statusLabel.setText("待开始");
                        statusLabel.setForeground(new Color(255, 140, 0));
                        
                        startStageButton.setEnabled(true);
                        startStageButton.setText("开始当前阶段");
                    } else {
                        statusLabel.setText("条件未满足");
                        statusLabel.setForeground(Color.RED);
                        
                        startStageButton.setEnabled(false);
                        startStageButton.setText("条件未满足");
                    }
                }
            }
        }
        
        dailyCostLabel.setText(String.format("%,.0f 元/天", rndSystem.getDailyCost()));
        
        updateStagesText();
    }
    
    private void updateStagesText() {
        StringBuilder sb = new StringBuilder();
        RnDSystem rndSystem = gameState.getRndSystem();
        
        sb.append("══════════════════════════════════════════\n");
        sb.append("              研发阶段列表\n");
        sb.append("══════════════════════════════════════════\n\n");
        
        for (int i = 0; i < rndSystem.getStages().size(); i++) {
            RnDSystem.RnDStage stage = rndSystem.getStages().get(i);
            
            String statusIcon;
            String statusText;
            Color statusColor;
            
            if (i < rndSystem.getCurrentStageIndex()) {
                statusIcon = "✓";
                statusText = "已完成";
            } else if (i == rndSystem.getCurrentStageIndex() && rndSystem.isRndInProgress()) {
                statusIcon = "●";
                statusText = "进行中 (" + rndSystem.getCurrentProgress() + "/" + stage.getTotalDays() + "天)";
            } else if (i == rndSystem.getCurrentStageIndex()) {
                statusIcon = "○";
                statusText = "待开始";
            } else {
                statusIcon = "□";
                statusText = "未解锁";
            }
            
            sb.append(String.format("%s. %s %s\n", i + 1, statusIcon, stage.getName()));
            sb.append(String.format("   描述: %s\n", stage.getDescription()));
            sb.append(String.format("   预计天数: %d 天\n", stage.getTotalDays()));
            sb.append(String.format("   状态: %s\n", statusText));
            
            if ("原型制造".equals(stage.getName()) && i == rndSystem.getCurrentStageIndex()) {
                boolean bomReady = gameState.getBom().isFulfilledByInventory(gameState.getInventory());
                sb.append(String.format("   BOM状态: %s\n", bomReady ? "已配齐 ✓" : "未配齐 ✗"));
            }
            
            sb.append("\n");
        }
        
        sb.append("══════════════════════════════════════════\n");
        sb.append("【研发提示】\n");
        sb.append("  1. 研发阶段必须按顺序完成\n");
        sb.append("  2. 原型制造阶段需要BOM物料齐全\n");
        sb.append("  3. 研发期间每天消耗额外资金\n");
        sb.append("  4. 完成所有研发后才能开始认证\n");
        
        stagesTextArea.setText(sb.toString());
        stagesTextArea.setCaretPosition(0);
    }
}
