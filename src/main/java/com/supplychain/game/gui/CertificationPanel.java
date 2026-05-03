package com.supplychain.game.gui;

import com.supplychain.game.GameState;
import com.supplychain.game.system.CertificationSystem;
import com.supplychain.game.system.RnDSystem;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CertificationPanel extends JPanel {
    private GameState gameState;
    private MainFrame mainFrame;
    
    private JProgressBar overallProgressBar;
    private JProgressBar currentStageProgressBar;
    private JLabel currentStageLabel;
    private JLabel statusLabel;
    private JLabel applicationFeeLabel;
    private JLabel dailyCostLabel;
    private JTextArea stagesTextArea;
    private JButton startCertificationButton;

    public CertificationPanel(GameState gameState, MainFrame mainFrame) {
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
        
        applicationFeeLabel = new JLabel();
        applicationFeeLabel.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
        
        dailyCostLabel = new JLabel();
        dailyCostLabel.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
        
        stagesTextArea = new JTextArea();
        stagesTextArea.setEditable(false);
        stagesTextArea.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
        stagesTextArea.setLineWrap(true);
        stagesTextArea.setWrapStyleWord(true);
        
        startCertificationButton = new JButton("申请认证");
        startCertificationButton.setFont(new Font("Microsoft YaHei", Font.BOLD, 12));
        startCertificationButton.setBackground(new Color(60, 179, 113));
        startCertificationButton.setForeground(Color.WHITE);
        startCertificationButton.setFocusPainted(false);
        startCertificationButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startCurrentCertification();
            }
        });
    }
    
    private void layoutComponents() {
        JPanel topPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        topPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), 
            "认证进度概览", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Microsoft YaHei", Font.BOLD, 12),
            new Color(60, 179, 113)
        ));
        
        JPanel overallPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        overallPanel.add(new JLabel("整体认证进度:"));
        overallPanel.add(overallProgressBar);
        
        JPanel currentPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        currentPanel.add(new JLabel("当前认证进度:"));
        currentPanel.add(currentStageProgressBar);
        
        topPanel.add(overallPanel);
        topPanel.add(currentPanel);
        
        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));
        
        JPanel infoPanel = new JPanel(new GridBagLayout());
        infoPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), 
            "当前认证信息", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Microsoft YaHei", Font.BOLD, 12),
            new Color(70, 130, 180)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        int gridy = 0;
        
        gbc.gridx = 0;
        gbc.gridy = gridy;
        infoPanel.add(new JLabel("当前认证:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        infoPanel.add(currentStageLabel, gbc);
        
        gridy++;
        
        gbc.gridx = 0;
        gbc.gridy = gridy;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        infoPanel.add(new JLabel("认证状态:"), gbc);
        
        gbc.gridx = 1;
        infoPanel.add(statusLabel, gbc);
        
        gridy++;
        
        gbc.gridx = 0;
        gbc.gridy = gridy;
        infoPanel.add(new JLabel("申请费用:"), gbc);
        
        gbc.gridx = 1;
        infoPanel.add(applicationFeeLabel, gbc);
        
        gridy++;
        
        gbc.gridx = 0;
        gbc.gridy = gridy;
        infoPanel.add(new JLabel("认证日成本:"), gbc);
        
        gbc.gridx = 1;
        infoPanel.add(dailyCostLabel, gbc);
        
        gridy++;
        
        gbc.gridx = 0;
        gbc.gridy = gridy;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        infoPanel.add(startCertificationButton, gbc);
        
        JScrollPane stagesScrollPane = new JScrollPane(stagesTextArea);
        stagesScrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), 
            "认证阶段详情", 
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
    
    private void startCurrentCertification() {
        CertificationSystem certSystem = gameState.getCertificationSystem();
        RnDSystem rndSystem = gameState.getRndSystem();
        
        if (!rndSystem.isAllStagesComplete()) {
            JOptionPane.showMessageDialog(this, 
                "需要先完成所有研发阶段才能开始认证！", 
                "条件未满足", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (certSystem.isFullyCertified()) {
            JOptionPane.showMessageDialog(this, "所有认证已完成！产品可以投产！", "提示", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        if (certSystem.isCertificationInProgress()) {
            JOptionPane.showMessageDialog(this, "当前认证正在进行中！", "提示", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        if (!certSystem.canStartCertification()) {
            CertificationSystem.CertificationStage currentStage = certSystem.getCurrentStage();
            if (currentStage != null) {
                JOptionPane.showMessageDialog(this, 
                    String.format("资金不足！需要 %,.0f 元申请费用。", currentStage.getApplicationFee()), 
                    "无法申请", 
                    JOptionPane.WARNING_MESSAGE);
            }
            return;
        }
        
        CertificationSystem.CertificationStage currentStage = certSystem.getCurrentStage();
        double appFee = currentStage.getApplicationFee();
        double dailyCost = certSystem.getDailyCost();
        
        String message = String.format(
            "确认申请认证？\n\n" +
            "认证项目: %s\n" +
            "申请费用: %,.0f 元\n" +
            "预计天数: %d 天\n" +
            "每日成本: %,.0f 元\n" +
            "预计总成本: %,.0f 元\n\n" +
            "注意：医疗认证过程严格且耗时，\n需要持续投入资金直到完成。",
            currentStage.getName(),
            appFee,
            currentStage.getTotalDays(),
            dailyCost,
            appFee + dailyCost * currentStage.getTotalDays()
        );
        
        int result = JOptionPane.showConfirmDialog(this, message, "确认申请", 
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        
        if (result == JOptionPane.YES_OPTION) {
            certSystem.startCurrentStage();
            mainFrame.updateDisplay();
        }
    }
    
    public void updateDisplay() {
        CertificationSystem certSystem = gameState.getCertificationSystem();
        RnDSystem rndSystem = gameState.getRndSystem();
        
        double overallProgress = certSystem.getOverallProgressPercentage();
        overallProgressBar.setValue((int) Math.round(overallProgress));
        overallProgressBar.setString(String.format("%.1f%%", overallProgress));
        
        double currentProgress = certSystem.getProgressPercentage();
        currentStageProgressBar.setValue((int) Math.round(currentProgress));
        currentStageProgressBar.setString(String.format("%.1f%%", currentProgress));
        
        if (!rndSystem.isAllStagesComplete()) {
            currentStageLabel.setText("需先完成研发");
            currentStageLabel.setForeground(Color.GRAY);
            
            statusLabel.setText("研发未完成");
            statusLabel.setForeground(Color.GRAY);
            
            applicationFeeLabel.setText("-");
            dailyCostLabel.setText("-");
            
            startCertificationButton.setEnabled(false);
            startCertificationButton.setText("需先完成研发");
        } else if (certSystem.isFullyCertified()) {
            currentStageLabel.setText("全部认证完成！");
            currentStageLabel.setForeground(new Color(0, 128, 0));
            
            statusLabel.setText("已完成");
            statusLabel.setForeground(new Color(0, 128, 0));
            
            applicationFeeLabel.setText("-");
            dailyCostLabel.setText("-");
            
            startCertificationButton.setEnabled(false);
            startCertificationButton.setText("全部完成");
        } else {
            CertificationSystem.CertificationStage currentStage = certSystem.getCurrentStage();
            if (currentStage != null) {
                currentStageLabel.setText(currentStage.getName());
                
                if (certSystem.isCertificationInProgress()) {
                    statusLabel.setText("进行中 (" + certSystem.getCurrentProgress() + "/" + currentStage.getTotalDays() + "天)");
                    statusLabel.setForeground(new Color(60, 179, 113));
                    
                    startCertificationButton.setEnabled(false);
                    startCertificationButton.setText("认证进行中...");
                } else {
                    if (certSystem.canStartCertification()) {
                        statusLabel.setText("待申请");
                        statusLabel.setForeground(new Color(255, 140, 0));
                        
                        startCertificationButton.setEnabled(true);
                        startCertificationButton.setText("申请认证");
                    } else {
                        statusLabel.setText("资金不足");
                        statusLabel.setForeground(Color.RED);
                        
                        startCertificationButton.setEnabled(false);
                        startCertificationButton.setText("资金不足");
                    }
                }
                
                applicationFeeLabel.setText(String.format("%,.0f 元", currentStage.getApplicationFee()));
            }
        }
        
        dailyCostLabel.setText(String.format("%,.0f 元/天", certSystem.getDailyCost()));
        
        updateStagesText();
    }
    
    private void updateStagesText() {
        StringBuilder sb = new StringBuilder();
        CertificationSystem certSystem = gameState.getCertificationSystem();
        RnDSystem rndSystem = gameState.getRndSystem();
        
        sb.append("═══════════════════════════════════════════════════\n");
        sb.append("                   医疗认证阶段列表\n");
        sb.append("═══════════════════════════════════════════════════\n\n");
        
        if (!rndSystem.isAllStagesComplete()) {
            sb.append("【提示】需要先完成所有研发阶段才能开始认证。\n\n");
        }
        
        for (int i = 0; i < certSystem.getStages().size(); i++) {
            CertificationSystem.CertificationStage stage = certSystem.getStages().get(i);
            
            String statusIcon;
            String statusText;
            
            if (!rndSystem.isAllStagesComplete()) {
                statusIcon = "■";
                statusText = "研发未完成";
            } else if (i < certSystem.getCurrentStageIndex()) {
                statusIcon = "✓";
                statusText = "已完成";
            } else if (i == certSystem.getCurrentStageIndex() && certSystem.isCertificationInProgress()) {
                statusIcon = "●";
                statusText = "进行中 (" + certSystem.getCurrentProgress() + "/" + stage.getTotalDays() + "天)";
            } else if (i == certSystem.getCurrentStageIndex()) {
                statusIcon = "○";
                statusText = "待申请";
            } else {
                statusIcon = "□";
                statusText = "未解锁";
            }
            
            sb.append(String.format("%s. %s %s\n", i + 1, statusIcon, stage.getName()));
            sb.append(String.format("   描述: %s\n", stage.getDescription()));
            sb.append(String.format("   预计天数: %d 天\n", stage.getTotalDays()));
            sb.append(String.format("   申请费用: %,.0f 元\n", stage.getApplicationFee()));
            sb.append(String.format("   状态: %s\n", statusText));
            sb.append("\n");
        }
        
        sb.append("═══════════════════════════════════════════════════\n");
        sb.append("【医疗认证提示】\n");
        sb.append("  1. ISO 13485: 质量管理体系基础认证\n");
        sb.append("  2. CE认证: 欧盟市场准入必需\n");
        sb.append("  3. FDA 510(k): 美国医疗器械上市许可\n");
        sb.append("  4. NMPA注册: 中国医疗器械审批最严格\n");
        sb.append("\n");
        sb.append("  认证期间每天消耗额外资金！\n");
        sb.append("  确保资金充足再开始认证流程。\n");
        
        stagesTextArea.setText(sb.toString());
        stagesTextArea.setCaretPosition(0);
    }
}
