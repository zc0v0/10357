package com.supplychain.game.gui;

import com.supplychain.game.GameState;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainFrame extends JFrame {
    private GameState gameState;
    
    // ========== 顶部状态栏组件 ==========
    private JLabel timeLabel;
    private JLabel moneyLabel;
    private JLabel burnRateLabel;
    private JLabel daysLeftLabel;
    private JProgressBar overallProgressBar;
    
    // ========== 左侧快捷操作面板 ==========
    private JButton nextDayBtn;
    private JButton nextWeekBtn;
    private JButton nextMonthBtn;
    private JButton quickProcureBtn;
    private JButton startRndBtn;
    private JButton startCertBtn;
    
    // ========== 中央仪表盘组件 ==========
    private JProgressBar rndProgressBar;
    private JLabel rndStageLabel;
    private JProgressBar certProgressBar;
    private JLabel certStageLabel;
    private JLabel bomStatusLabel;
    private JLabel pendingOrdersLabel;
    private JLabel inventoryValueLabel;
    private JTextArea statusTextArea;
    
    // ========== 底部事件日志 ==========
    private JTextArea eventLogTextArea;
    
    // ========== 功能面板 (保留用于详细查看) ==========
    private JPanel mainContentPanel;
    private CardLayout cardLayout;
    
    private DashboardPanel dashboardPanel;
    private ProcurementPanel procurementPanel;
    private BOMPanel bomPanel;
    private InventoryPanel inventoryPanel;
    private RnDPanel rndPanel;
    private CertificationPanel certificationPanel;
    private EventLogPanel eventLogPanel;

    public MainFrame(GameState gameState) {
        this.gameState = gameState;
        
        setTitle("供应链统筹模拟 - 高端医疗器械投产");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1600, 950);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(1400, 800));
        setBackground(StyleManager.BG_MAIN);
        
        initializeComponents();
        layoutComponents();
        updateDisplay();
    }
    
    private void initializeComponents() {
        // 状态栏标签
        timeLabel = new JLabel();
        StyleManager.styleSubtitleLabel(timeLabel);
        
        moneyLabel = new JLabel();
        moneyLabel.setFont(StyleManager.FONT_LARGE);
        
        burnRateLabel = new JLabel();
        StyleManager.styleSecondaryLabel(burnRateLabel);
        
        daysLeftLabel = new JLabel();
        StyleManager.styleSecondaryLabel(daysLeftLabel);
        
        overallProgressBar = new JProgressBar(0, 100);
        overallProgressBar.setStringPainted(true);
        overallProgressBar.setPreferredSize(new Dimension(250, 30));
        overallProgressBar.setFont(StyleManager.FONT_HEADER);
        
        // 快捷操作按钮
        nextDayBtn = new JButton("下一天");
        StyleManager.stylePrimaryButton(nextDayBtn);
        nextDayBtn.setPreferredSize(new Dimension(120, 40));
        
        nextWeekBtn = new JButton("下一周");
        StyleManager.styleSuccessButton(nextWeekBtn);
        nextWeekBtn.setPreferredSize(new Dimension(120, 40));
        
        nextMonthBtn = new JButton("下一月");
        StyleManager.styleWarningButton(nextMonthBtn);
        nextMonthBtn.setPreferredSize(new Dimension(120, 40));
        
        quickProcureBtn = new JButton("快速采购");
        quickProcureBtn.setFont(StyleManager.FONT_HEADER);
        quickProcureBtn.setPreferredSize(new Dimension(120, 40));
        quickProcureBtn.setBackground(StyleManager.PROGRESS_PURPLE);
        quickProcureBtn.setForeground(Color.WHITE);
        quickProcureBtn.setFocusPainted(false);
        
        startRndBtn = new JButton("开始研发");
        StyleManager.stylePrimaryButton(startRndBtn);
        startRndBtn.setPreferredSize(new Dimension(120, 40));
        
        startCertBtn = new JButton("开始认证");
        StyleManager.styleSuccessButton(startCertBtn);
        startCertBtn.setPreferredSize(new Dimension(120, 40));
        
        // 进度条
        rndProgressBar = new JProgressBar(0, 100);
        rndProgressBar.setStringPainted(true);
        rndProgressBar.setPreferredSize(new Dimension(200, 25));
        rndProgressBar.setFont(StyleManager.FONT_DEFAULT);
        
        certProgressBar = new JProgressBar(0, 100);
        certProgressBar.setStringPainted(true);
        certProgressBar.setPreferredSize(new Dimension(200, 25));
        certProgressBar.setFont(StyleManager.FONT_DEFAULT);
        
        // 状态标签
        rndStageLabel = new JLabel();
        StyleManager.styleDefaultLabel(rndStageLabel);
        
        certStageLabel = new JLabel();
        StyleManager.styleDefaultLabel(certStageLabel);
        
        bomStatusLabel = new JLabel();
        StyleManager.styleHeaderLabel(bomStatusLabel);
        
        pendingOrdersLabel = new JLabel();
        StyleManager.styleDefaultLabel(pendingOrdersLabel);
        
        inventoryValueLabel = new JLabel();
        StyleManager.styleDefaultLabel(inventoryValueLabel);
        
        // 状态文本区域
        statusTextArea = new JTextArea();
        statusTextArea.setEditable(false);
        statusTextArea.setFont(StyleManager.FONT_MONO);
        statusTextArea.setLineWrap(true);
        statusTextArea.setWrapStyleWord(true);
        statusTextArea.setBackground(StyleManager.BG_STATUS);
        statusTextArea.setForeground(StyleManager.TEXT_PRIMARY);
        
        // 事件日志
        eventLogTextArea = new JTextArea();
        eventLogTextArea.setEditable(false);
        eventLogTextArea.setFont(StyleManager.FONT_SMALL);
        eventLogTextArea.setLineWrap(true);
        eventLogTextArea.setWrapStyleWord(true);
        eventLogTextArea.setBackground(StyleManager.BG_PANEL);
        eventLogTextArea.setForeground(StyleManager.TEXT_SECONDARY);
        
        // 功能面板
        cardLayout = new CardLayout();
        mainContentPanel = new JPanel(cardLayout);
        mainContentPanel.setBackground(StyleManager.BG_MAIN);
        
        dashboardPanel = new DashboardPanel(gameState, this);
        procurementPanel = new ProcurementPanel(gameState, this);
        bomPanel = new BOMPanel(gameState, this);
        inventoryPanel = new InventoryPanel(gameState, this);
        rndPanel = new RnDPanel(gameState, this);
        certificationPanel = new CertificationPanel(gameState, this);
        eventLogPanel = new EventLogPanel(gameState, this);
        
        mainContentPanel.add(dashboardPanel, "Dashboard");
        mainContentPanel.add(procurementPanel, "Procurement");
        mainContentPanel.add(bomPanel, "BOM");
        mainContentPanel.add(inventoryPanel, "Inventory");
        mainContentPanel.add(rndPanel, "RnD");
        mainContentPanel.add(certificationPanel, "Certification");
        mainContentPanel.add(eventLogPanel, "EventLog");
        
        // 添加按钮事件
        nextDayBtn.addActionListener(e -> advanceDays(1));
        nextWeekBtn.addActionListener(e -> advanceDays(7));
        nextMonthBtn.addActionListener(e -> advanceDays(30));
        quickProcureBtn.addActionListener(e -> cardLayout.show(mainContentPanel, "Procurement"));
        startRndBtn.addActionListener(e -> toggleRnd());
        startCertBtn.addActionListener(e -> toggleCert());
    }
    
    private void layoutComponents() {
        setLayout(new BorderLayout(0, 0));
        
        // ========== 顶部状态栏 ==========
        JPanel topPanel = new JPanel(new BorderLayout(10, 0));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        topPanel.setBackground(StyleManager.BG_HEADER);
        
        // 左侧状态信息
        JPanel statusLeftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 5));
        statusLeftPanel.setOpaque(false);
        
        // 时间信息
        JPanel timePanel = createInfoPanel("项目时间", timeLabel, StyleManager.TEXT_PRIMARY);
        statusLeftPanel.add(timePanel);
        
        // 资金信息
        JPanel moneyPanel = createInfoPanel("可用资金", moneyLabel, StyleManager.TEXT_SUCCESS);
        statusLeftPanel.add(moneyPanel);
        
        // 消耗信息
        JPanel burnPanel = createInfoPanel("每日消耗", burnRateLabel, StyleManager.TEXT_SECONDARY);
        statusLeftPanel.add(burnPanel);
        
        // 资金剩余天数
        JPanel daysPanel = createInfoPanel("资金预警", daysLeftLabel, StyleManager.TEXT_WARNING);
        statusLeftPanel.add(daysPanel);
        
        // 右侧进度条
        JPanel progressPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 5));
        progressPanel.setOpaque(false);
        
        JLabel progressLabel = new JLabel("整体进度:");
        StyleManager.styleHeaderLabel(progressLabel);
        progressPanel.add(progressLabel);
        progressPanel.add(overallProgressBar);
        
        topPanel.add(statusLeftPanel, BorderLayout.WEST);
        topPanel.add(progressPanel, BorderLayout.EAST);
        
        // ========== 左侧快捷操作面板 ==========
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 10));
        leftPanel.setBackground(StyleManager.BG_PANEL);
        leftPanel.setPreferredSize(new Dimension(180, 0));
        
        // 时间控制
        JPanel timeControlPanel = new JPanel();
        timeControlPanel.setLayout(new BoxLayout(timeControlPanel, BoxLayout.Y_AXIS));
        timeControlPanel.setBorder(StyleManager.createTitledBorder("时间控制", StyleManager.TEXT_PRIMARY));
        timeControlPanel.setOpaque(false);
        timeControlPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        nextDayBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        nextWeekBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        nextMonthBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        timeControlPanel.add(nextDayBtn);
        timeControlPanel.add(Box.createVerticalStrut(8));
        timeControlPanel.add(nextWeekBtn);
        timeControlPanel.add(Box.createVerticalStrut(8));
        timeControlPanel.add(nextMonthBtn);
        
        // 快捷操作
        JPanel quickActionPanel = new JPanel();
        quickActionPanel.setLayout(new BoxLayout(quickActionPanel, BoxLayout.Y_AXIS));
        quickActionPanel.setBorder(StyleManager.createTitledBorder("快捷操作", StyleManager.TEXT_PRIMARY));
        quickActionPanel.setOpaque(false);
        quickActionPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        quickProcureBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        startRndBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        startCertBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        quickActionPanel.add(quickProcureBtn);
        quickActionPanel.add(Box.createVerticalStrut(8));
        quickActionPanel.add(startRndBtn);
        quickActionPanel.add(Box.createVerticalStrut(8));
        quickActionPanel.add(startCertBtn);
        
        // 功能导航
        JPanel navPanel = new JPanel();
        navPanel.setLayout(new BoxLayout(navPanel, BoxLayout.Y_AXIS));
        navPanel.setBorder(StyleManager.createTitledBorder("功能导航", StyleManager.TEXT_PRIMARY));
        navPanel.setOpaque(false);
        navPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JButton[] navButtons = {
            createNavButton("仪表盘", "Dashboard"),
            createNavButton("采购系统", "Procurement"),
            createNavButton("BOM管理", "BOM"),
            createNavButton("库存管理", "Inventory"),
            createNavButton("研发进度", "RnD"),
            createNavButton("认证系统", "Certification"),
            createNavButton("事件日志", "EventLog")
        };
        
        for (JButton btn : navButtons) {
            btn.setAlignmentX(Component.LEFT_ALIGNMENT);
            navPanel.add(btn);
            navPanel.add(Box.createVerticalStrut(5));
        }
        
        leftPanel.add(timeControlPanel);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(quickActionPanel);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(navPanel);
        leftPanel.add(Box.createVerticalGlue());
        
        // ========== 中央区域 ==========
        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 15));
        centerPanel.setBackground(StyleManager.BG_MAIN);
        
        // 顶部关键指标
        JPanel keyMetricsPanel = new JPanel(new GridLayout(1, 4, 15, 0));
        keyMetricsPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        keyMetricsPanel.setOpaque(false);
        
        // 研发进度卡片
        JPanel rndCard = createMetricCard("研发进度", rndProgressBar, rndStageLabel, StyleManager.PROGRESS_BLUE);
        
        // 认证进度卡片
        JPanel certCard = createMetricCard("认证进度", certProgressBar, certStageLabel, StyleManager.PROGRESS_GREEN);
        
        // BOM状态卡片
        JPanel bomCard = createStatusCard("BOM状态", bomStatusLabel, StyleManager.BG_INFO);
        
        // 订单库存卡片
        JPanel orderCard = createDualStatusCard("待到货订单", pendingOrdersLabel, "库存价值", inventoryValueLabel, StyleManager.BG_WARNING);
        
        keyMetricsPanel.add(rndCard);
        keyMetricsPanel.add(certCard);
        keyMetricsPanel.add(bomCard);
        keyMetricsPanel.add(orderCard);
        
        // 主内容区域 (使用卡片布局切换)
        JPanel contentWrapper = new JPanel(new BorderLayout());
        contentWrapper.setOpaque(false);
        contentWrapper.add(mainContentPanel, BorderLayout.CENTER);
        
        centerPanel.add(keyMetricsPanel, BorderLayout.NORTH);
        centerPanel.add(contentWrapper, BorderLayout.CENTER);
        
        // ========== 底部事件日志 ==========
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15));
        bottomPanel.setBackground(StyleManager.BG_MAIN);
        bottomPanel.setPreferredSize(new Dimension(0, 150));
        
        JScrollPane logScrollPane = new JScrollPane(eventLogTextArea);
        logScrollPane.setBorder(StyleManager.createTitledBorder("实时事件日志", StyleManager.TEXT_PRIMARY));
        logScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        
        bottomPanel.add(logScrollPane, BorderLayout.CENTER);
        
        // ========== 整体布局 ==========
        add(topPanel, BorderLayout.NORTH);
        add(leftPanel, BorderLayout.WEST);
        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }
    
    private JPanel createInfoPanel(String label, JLabel value, Color valueColor) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        
        JLabel titleLabel = new JLabel(label);
        titleLabel.setFont(StyleManager.FONT_SMALL);
        titleLabel.setForeground(StyleManager.TEXT_MUTED);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        value.setForeground(valueColor);
        value.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        panel.add(titleLabel);
        panel.add(value);
        
        return panel;
    }
    
    private JPanel createMetricCard(String title, JProgressBar progressBar, JLabel stageLabel, Color accentColor) {
        JPanel card = new JPanel(new BorderLayout(5, 5));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(StyleManager.BORDER_LIGHT),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        card.setBackground(StyleManager.BG_PANEL);
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(StyleManager.FONT_HEADER);
        titleLabel.setForeground(StyleManager.TEXT_PRIMARY);
        
        progressBar.setForeground(accentColor);
        
        stageLabel.setForeground(StyleManager.TEXT_SECONDARY);
        
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setOpaque(false);
        contentPanel.add(progressBar);
        contentPanel.add(Box.createVerticalStrut(5));
        contentPanel.add(stageLabel);
        
        card.add(titleLabel, BorderLayout.NORTH);
        card.add(contentPanel, BorderLayout.CENTER);
        
        return card;
    }
    
    private JPanel createStatusCard(String title, JLabel statusLabel, Color bgColor) {
        JPanel card = new JPanel(new BorderLayout(5, 5));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(StyleManager.BORDER_LIGHT),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        card.setBackground(bgColor);
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(StyleManager.FONT_HEADER);
        titleLabel.setForeground(StyleManager.TEXT_PRIMARY);
        
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        card.add(titleLabel, BorderLayout.NORTH);
        card.add(statusLabel, BorderLayout.CENTER);
        
        return card;
    }
    
    private JPanel createDualStatusCard(String title1, JLabel label1, String title2, JLabel label2, Color bgColor) {
        JPanel card = new JPanel(new GridLayout(2, 2, 5, 5));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(StyleManager.BORDER_LIGHT),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        card.setBackground(bgColor);
        
        JLabel title1Label = new JLabel(title1);
        title1Label.setFont(StyleManager.FONT_SMALL);
        title1Label.setForeground(StyleManager.TEXT_MUTED);
        
        JLabel title2Label = new JLabel(title2);
        title2Label.setFont(StyleManager.FONT_SMALL);
        title2Label.setForeground(StyleManager.TEXT_MUTED);
        
        card.add(title1Label);
        card.add(title2Label);
        card.add(label1);
        card.add(label2);
        
        return card;
    }
    
    private JButton createNavButton(String text, String cardName) {
        JButton button = new JButton(text);
        button.setFont(StyleManager.FONT_DEFAULT);
        button.setForeground(StyleManager.TEXT_PRIMARY);
        button.setBackground(StyleManager.BG_STATUS);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setPreferredSize(new Dimension(140, 30));
        button.setMaximumSize(new Dimension(140, 30));
        
        button.addActionListener(e -> cardLayout.show(mainContentPanel, cardName));
        
        return button;
    }
    
    private void advanceDays(int days) {
        for (int i = 0; i < days; i++) {
            if (gameState.isGameOver()) {
                break;
            }
            
            gameState.advanceDay();
            
            if (gameState.getRndSystem().isRndInProgress()) {
                gameState.getRndSystem().advanceProgress();
            }
            
            if (gameState.getCertificationSystem().isCertificationInProgress()) {
                gameState.getCertificationSystem().advanceProgress();
            }
        }
        
        updateDisplay();
        
        if (gameState.isGameOver()) {
            showGameOver();
        }
    }
    
    private void toggleRnd() {
        if (gameState.isGameOver()) return;
        
        if (gameState.getRndSystem().isAllStagesComplete()) {
            JOptionPane.showMessageDialog(this, "所有研发已完成！", "提示", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        if (gameState.getRndSystem().isRndInProgress()) {
            JOptionPane.showMessageDialog(this, "研发正在进行中！", "提示", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        if (!gameState.getRndSystem().canStartStage()) {
            String msg = "无法开始研发！";
            if ("原型制造".equals(gameState.getRndSystem().getCurrentStage().getName())) {
                msg = "原型制造阶段需要BOM物料全部配齐！\n请先采购所有所需元器件。";
            }
            JOptionPane.showMessageDialog(this, msg, "条件未满足", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int result = JOptionPane.showConfirmDialog(this, 
            "确定开始当前研发阶段？\n开始后每天将消耗额外研发成本。", 
            "确认开始", 
            JOptionPane.YES_NO_OPTION);
        
        if (result == JOptionPane.YES_OPTION) {
            gameState.getRndSystem().startCurrentStage();
            updateDisplay();
        }
    }
    
    private void toggleCert() {
        if (gameState.isGameOver()) return;
        
        if (!gameState.getRndSystem().isAllStagesComplete()) {
            JOptionPane.showMessageDialog(this, 
                "需要先完成所有研发阶段才能开始认证！", 
                "条件未满足", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (gameState.getCertificationSystem().isFullyCertified()) {
            JOptionPane.showMessageDialog(this, "所有认证已完成！", "提示", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        if (gameState.getCertificationSystem().isCertificationInProgress()) {
            JOptionPane.showMessageDialog(this, "认证正在进行中！", "提示", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        if (!gameState.getCertificationSystem().canStartCertification()) {
            JOptionPane.showMessageDialog(this, 
                "资金不足以支付认证申请费用！", 
                "资金不足", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int result = JOptionPane.showConfirmDialog(this, 
            "确定申请当前认证？\n需要支付申请费用且认证期间每天消耗额外成本。", 
            "确认申请", 
            JOptionPane.YES_NO_OPTION);
        
        if (result == JOptionPane.YES_OPTION) {
            gameState.getCertificationSystem().startCurrentStage();
            updateDisplay();
        }
    }
    
    private void showGameOver() {
        String message;
        String title;
        int messageType;
        
        if (gameState.isVictory()) {
            message = "恭喜！项目大获成功！\n\n" +
                     "你成功完成了高端医疗器械的所有认证！\n\n" +
                     "项目总用时：" + gameState.getCurrentDay() + " 天\n" +
                     "剩余资金：" + String.format("%,.0f", gameState.getMoney()) + " 元\n\n" +
                     "产品可以正式投产上市了！";
            title = "项目成功！";
            messageType = JOptionPane.INFORMATION_MESSAGE;
        } else {
            if (gameState.getMoney() < 0) {
                message = "资金链断裂！项目失败！\n\n" +
                         "资金耗尽于第 " + gameState.getCurrentDay() + " 天\n\n" +
                         "未能完成项目，公司破产！\n\n" +
                         "建议：合理控制采购成本，避免资金耗尽。";
            } else {
                message = "时间耗尽！项目失败！\n\n" +
                         "未能在 " + gameState.getMaxDays() + " 天内完成所有认证\n\n" +
                         "市场机会已失，项目终止！\n\n" +
                         "建议：提前规划时间，加快研发和认证进度。";
            }
            title = "项目失败";
            messageType = JOptionPane.ERROR_MESSAGE;
        }
        
        JOptionPane.showMessageDialog(this, message, title, messageType);
    }
    
    public void updateDisplay() {
        int currentDay = gameState.getCurrentDay();
        int maxDays = gameState.getMaxDays();
        int daysRemaining = maxDays - currentDay;
        
        // 更新时间显示
        timeLabel.setText("第 " + currentDay + " 天 / " + maxDays + " 天");
        
        // 更新资金显示
        double money = gameState.getMoney();
        moneyLabel.setText(String.format("%,.0f 元", money));
        moneyLabel.setForeground(StyleManager.getMoneyColor(money, 100000, 500000));
        
        // 更新消耗显示
        double burnRate = gameState.getFinanceSystem().calculateBurnRate();
        burnRateLabel.setText(String.format("%,.0f 元/天", burnRate));
        
        // 更新资金剩余天数
        int daysUntilInsolvency = gameState.getFinanceSystem().getDaysUntilInsolvency();
        if (daysUntilInsolvency == Integer.MAX_VALUE) {
            daysLeftLabel.setText("资金充足");
            daysLeftLabel.setForeground(StyleManager.TEXT_SUCCESS);
        } else {
            daysLeftLabel.setText("约 " + daysUntilInsolvency + " 天");
            daysLeftLabel.setForeground(StyleManager.getDaysColor(daysUntilInsolvency, 30, 90));
        }
        
        // 更新整体进度
        double rndProgress = gameState.getRndSystem().getOverallProgressPercentage();
        double certProgress = gameState.getCertificationSystem().getOverallProgressPercentage();
        double overallProgress = (rndProgress + certProgress) / 2;
        
        overallProgressBar.setValue((int) Math.round(overallProgress));
        overallProgressBar.setString(String.format("%.1f%%", overallProgress));
        overallProgressBar.setForeground(StyleManager.getProgressColor(overallProgress));
        
        // 更新研发进度
        rndProgressBar.setValue((int) Math.round(rndProgress));
        rndProgressBar.setString(String.format("%.1f%%", rndProgress));
        rndProgressBar.setForeground(StyleManager.PROGRESS_BLUE);
        
        if (gameState.getRndSystem().isAllStagesComplete()) {
            rndStageLabel.setText("全部完成 ✓");
            rndStageLabel.setForeground(StyleManager.TEXT_SUCCESS);
        } else if (gameState.getRndSystem().isRndInProgress()) {
            rndStageLabel.setText("进行中: " + gameState.getRndSystem().getCurrentStage().getName());
            rndStageLabel.setForeground(StyleManager.TEXT_INFO);
        } else {
            rndStageLabel.setText("待开始: " + (gameState.getRndSystem().getCurrentStage() != null ? 
                gameState.getRndSystem().getCurrentStage().getName() : "-"));
            rndStageLabel.setForeground(StyleManager.TEXT_MUTED);
        }
        
        // 更新认证进度
        certProgressBar.setValue((int) Math.round(certProgress));
        certProgressBar.setString(String.format("%.1f%%", certProgress));
        certProgressBar.setForeground(StyleManager.PROGRESS_GREEN);
        
        if (!gameState.getRndSystem().isAllStagesComplete()) {
            certStageLabel.setText("需先完成研发");
            certStageLabel.setForeground(StyleManager.TEXT_MUTED);
        } else if (gameState.getCertificationSystem().isFullyCertified()) {
            certStageLabel.setText("全部完成 ✓");
            certStageLabel.setForeground(StyleManager.TEXT_SUCCESS);
        } else if (gameState.getCertificationSystem().isCertificationInProgress()) {
            certStageLabel.setText("进行中: " + gameState.getCertificationSystem().getCurrentStage().getName());
            certStageLabel.setForeground(StyleManager.TEXT_INFO);
        } else {
            certStageLabel.setText("待申请: " + (gameState.getCertificationSystem().getCurrentStage() != null ? 
                gameState.getCertificationSystem().getCurrentStage().getName() : "-"));
            certStageLabel.setForeground(StyleManager.TEXT_MUTED);
        }
        
        // 更新BOM状态
        boolean bomFulfilled = gameState.getBom().isFulfilledByInventory(gameState.getInventory());
        if (bomFulfilled) {
            bomStatusLabel.setText("已配齐 ✓");
            bomStatusLabel.setForeground(StyleManager.TEXT_SUCCESS);
        } else {
            bomStatusLabel.setText("物料不足 ✗");
            bomStatusLabel.setForeground(StyleManager.TEXT_DANGER);
        }
        
        // 更新订单和库存
        long pendingCount = gameState.getPurchaseOrders().stream()
            .filter(o -> "PENDING".equals(o.getStatus())).count();
        pendingOrdersLabel.setText(pendingCount + " 个");
        pendingOrdersLabel.setForeground(pendingCount > 0 ? StyleManager.TEXT_WARNING : StyleManager.TEXT_MUTED);
        
        double inventoryValue = gameState.getInventory().getTotalInventoryValue();
        inventoryValueLabel.setText(String.format("%,.0f 元", inventoryValue));
        
        // 更新按钮状态
        startRndBtn.setEnabled(!gameState.getRndSystem().isAllStagesComplete() && 
                                !gameState.getRndSystem().isRndInProgress() &&
                                gameState.getRndSystem().canStartStage());
        startRndBtn.setText(gameState.getRndSystem().isRndInProgress() ? "进行中..." : 
                           (gameState.getRndSystem().isAllStagesComplete() ? "已完成" : "开始研发"));
        
        startCertBtn.setEnabled(gameState.getRndSystem().isAllStagesComplete() && 
                                 !gameState.getCertificationSystem().isFullyCertified() &&
                                 !gameState.getCertificationSystem().isCertificationInProgress() &&
                                 gameState.getCertificationSystem().canStartCertification());
        startCertBtn.setText(gameState.getCertificationSystem().isCertificationInProgress() ? "进行中..." :
                            (gameState.getCertificationSystem().isFullyCertified() ? "已完成" : "开始认证"));
        
        // 更新事件日志
        StringBuilder logBuilder = new StringBuilder();
        for (String event : gameState.getEventLog()) {
            logBuilder.append(event).append("\n");
            logBuilder.append("────────────────────────────────────────\n");
        }
        eventLogTextArea.setText(logBuilder.toString());
        eventLogTextArea.setCaretPosition(0);
        
        // 更新功能面板
        dashboardPanel.updateDisplay();
        procurementPanel.updateDisplay();
        bomPanel.updateDisplay();
        inventoryPanel.updateDisplay();
        rndPanel.updateDisplay();
        certificationPanel.updateDisplay();
        eventLogPanel.updateDisplay();
    }

    public GameState getGameState() {
        return gameState;
    }
}
