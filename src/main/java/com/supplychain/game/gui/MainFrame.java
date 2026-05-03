package com.supplychain.game.gui;

import com.supplychain.game.GameState;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class MainFrame extends JFrame {
    private GameState gameState;
    
    // ========== 顶部状态栏组件 ==========
    private JLabel timeLabel;
    private JLabel moneyLabel;
    private JLabel burnRateLabel;
    private JLabel daysLeftLabel;
    private JProgressBar overallProgressBar;
    
    // ========== 左侧面板按钮 ==========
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
    
    // ========== 底部事件日志 ==========
    private JTextArea eventLogTextArea;
    
    // ========== 功能面板 ==========
    private JPanel mainContentPanel;
    private CardLayout cardLayout;
    
    private DashboardPanel dashboardPanel;
    private ProcurementPanel procurementPanel;
    private BOMPanel bomPanel;
    private InventoryPanel inventoryPanel;
    private RnDPanel rndPanel;
    private CertificationPanel certificationPanel;
    private EventLogPanel eventLogPanel;
    
    // ========== 按钮尺寸常量 ==========
    private static final int BTN_WIDTH = 170;
    private static final int BTN_HEIGHT = 45;
    private static final Dimension BTN_SIZE = new Dimension(BTN_WIDTH, BTN_HEIGHT);

    public MainFrame(GameState gameState) {
        this.gameState = gameState;
        
        setTitle("供应链统筹模拟 - 高端医疗器械投产");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1600, 950);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(1400, 800));
        setBackground(StyleManager.BG_MAIN);
        
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        initializeComponents();
        layoutComponents();
        updateDisplay();
    }
    
    private void initializeComponents() {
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
        
        nextDayBtn = createStyledButton("下一天", StyleManager.BTN_PRIMARY_BG);
        nextWeekBtn = createStyledButton("下一周", StyleManager.BTN_SUCCESS_BG);
        nextMonthBtn = createStyledButton("下一月", StyleManager.BTN_WARNING_BG);
        
        quickProcureBtn = createStyledButton("快速采购", StyleManager.PROGRESS_PURPLE);
        startRndBtn = createStyledButton("开始研发", StyleManager.BTN_PRIMARY_BG);
        startCertBtn = createStyledButton("开始认证", StyleManager.BTN_SUCCESS_BG);
        
        rndProgressBar = new JProgressBar(0, 100);
        rndProgressBar.setStringPainted(true);
        rndProgressBar.setPreferredSize(new Dimension(200, 25));
        rndProgressBar.setFont(StyleManager.FONT_DEFAULT);
        
        certProgressBar = new JProgressBar(0, 100);
        certProgressBar.setStringPainted(true);
        certProgressBar.setPreferredSize(new Dimension(200, 25));
        certProgressBar.setFont(StyleManager.FONT_DEFAULT);
        
        rndStageLabel = new JLabel();
        StyleManager.styleDefaultLabel(rndStageLabel);
        
        certStageLabel = new JLabel();
        StyleManager.styleDefaultLabel(certStageLabel);
        
        bomStatusLabel = new JLabel();
        StyleManager.styleHeaderLabel(bomStatusLabel);
        bomStatusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        pendingOrdersLabel = new JLabel();
        StyleManager.styleDefaultLabel(pendingOrdersLabel);
        
        inventoryValueLabel = new JLabel();
        StyleManager.styleDefaultLabel(inventoryValueLabel);
        
        eventLogTextArea = new JTextArea();
        eventLogTextArea.setEditable(false);
        eventLogTextArea.setFont(StyleManager.FONT_SMALL);
        eventLogTextArea.setLineWrap(true);
        eventLogTextArea.setWrapStyleWord(true);
        eventLogTextArea.setBackground(StyleManager.BG_PANEL);
        eventLogTextArea.setForeground(StyleManager.TEXT_PRIMARY);
        eventLogTextArea.setMargin(new Insets(5, 5, 5, 5));
        
        cardLayout = new CardLayout();
        mainContentPanel = new JPanel(cardLayout);
        mainContentPanel.setBackground(StyleManager.BG_MAIN);
        mainContentPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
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
        
        nextDayBtn.addActionListener(e -> advanceDays(1));
        nextWeekBtn.addActionListener(e -> advanceDays(7));
        nextMonthBtn.addActionListener(e -> advanceDays(30));
        quickProcureBtn.addActionListener(e -> cardLayout.show(mainContentPanel, "Procurement"));
        startRndBtn.addActionListener(e -> toggleRnd());
        startCertBtn.addActionListener(e -> toggleCert());
    }
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setPreferredSize(BTN_SIZE);
        button.setMinimumSize(BTN_SIZE);
        button.setMaximumSize(BTN_SIZE);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Microsoft YaHei", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorderPainted(true);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createRaisedBevelBorder());
        return button;
    }
    
    private JButton createNavButton(String text, String cardName) {
        JButton button = new JButton(text);
        button.setPreferredSize(BTN_SIZE);
        button.setMinimumSize(BTN_SIZE);
        button.setMaximumSize(BTN_SIZE);
        button.setBackground(new Color(240, 240, 245));
        button.setForeground(StyleManager.TEXT_PRIMARY);
        button.setFont(new Font("Microsoft YaHei", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorderPainted(true);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        button.addActionListener(e -> cardLayout.show(mainContentPanel, cardName));
        return button;
    }
    
    private void layoutComponents() {
        setLayout(new BorderLayout(0, 0));
        
        JPanel topPanel = new JPanel(new BorderLayout(10, 0));
        topPanel.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));
        topPanel.setBackground(StyleManager.BG_HEADER);
        
        JPanel statusLeftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 25, 5));
        statusLeftPanel.setOpaque(false);
        
        statusLeftPanel.add(createInfoPanel("项目时间", timeLabel, StyleManager.TEXT_PRIMARY));
        statusLeftPanel.add(createInfoPanel("可用资金", moneyLabel, StyleManager.TEXT_SUCCESS));
        statusLeftPanel.add(createInfoPanel("每日消耗", burnRateLabel, StyleManager.TEXT_SECONDARY));
        statusLeftPanel.add(createInfoPanel("资金预警", daysLeftLabel, StyleManager.TEXT_WARNING));
        
        JPanel progressPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 5));
        progressPanel.setOpaque(false);
        
        JLabel progressLabel = new JLabel("整体进度:");
        StyleManager.styleHeaderLabel(progressLabel);
        progressPanel.add(progressLabel);
        progressPanel.add(overallProgressBar);
        
        topPanel.add(statusLeftPanel, BorderLayout.WEST);
        topPanel.add(progressPanel, BorderLayout.EAST);
        
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 10));
        leftPanel.setBackground(new Color(245, 245, 250));
        leftPanel.setPreferredSize(new Dimension(200, 0));
        
        JPanel timeControlPanel = new JPanel();
        timeControlPanel.setLayout(new BoxLayout(timeControlPanel, BoxLayout.Y_AXIS));
        timeControlPanel.setBorder(createTitledBorder("时间控制"));
        timeControlPanel.setOpaque(false);
        timeControlPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JPanel timeBtnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
        timeBtnPanel.setOpaque(false);
        timeBtnPanel.add(nextDayBtn);
        timeBtnPanel.add(nextWeekBtn);
        timeBtnPanel.add(nextMonthBtn);
        
        timeControlPanel.add(timeBtnPanel);
        
        JPanel quickActionPanel = new JPanel();
        quickActionPanel.setLayout(new BoxLayout(quickActionPanel, BoxLayout.Y_AXIS));
        quickActionPanel.setBorder(createTitledBorder("快捷操作"));
        quickActionPanel.setOpaque(false);
        quickActionPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JPanel quickBtnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
        quickBtnPanel.setOpaque(false);
        quickBtnPanel.add(quickProcureBtn);
        quickBtnPanel.add(startRndBtn);
        quickBtnPanel.add(startCertBtn);
        
        quickActionPanel.add(quickBtnPanel);
        
        JPanel navPanel = new JPanel();
        navPanel.setLayout(new BoxLayout(navPanel, BoxLayout.Y_AXIS));
        navPanel.setBorder(createTitledBorder("功能导航"));
        navPanel.setOpaque(false);
        navPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JPanel navBtnPanel = new JPanel(new GridLayout(0, 1, 0, 8));
        navBtnPanel.setOpaque(false);
        navBtnPanel.add(createNavButton("仪表盘", "Dashboard"));
        navBtnPanel.add(createNavButton("采购系统", "Procurement"));
        navBtnPanel.add(createNavButton("BOM管理", "BOM"));
        navBtnPanel.add(createNavButton("库存管理", "Inventory"));
        navBtnPanel.add(createNavButton("研发进度", "RnD"));
        navBtnPanel.add(createNavButton("认证系统", "Certification"));
        navBtnPanel.add(createNavButton("事件日志", "EventLog"));
        
        navPanel.add(navBtnPanel);
        
        leftPanel.add(timeControlPanel);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(quickActionPanel);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(navPanel);
        leftPanel.add(Box.createVerticalGlue());
        
        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 15));
        centerPanel.setBackground(StyleManager.BG_MAIN);
        
        JPanel keyMetricsPanel = new JPanel(new GridLayout(1, 4, 15, 0));
        keyMetricsPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        keyMetricsPanel.setOpaque(false);
        
        JPanel rndCard = createMetricCard("研发进度", rndProgressBar, rndStageLabel, StyleManager.PROGRESS_BLUE);
        JPanel certCard = createMetricCard("认证进度", certProgressBar, certStageLabel, StyleManager.PROGRESS_GREEN);
        JPanel bomCard = createStatusCard("BOM状态", bomStatusLabel, StyleManager.BG_INFO);
        JPanel orderCard = createDualStatusCard("待到货订单", pendingOrdersLabel, "库存价值", inventoryValueLabel, StyleManager.BG_WARNING);
        
        keyMetricsPanel.add(rndCard);
        keyMetricsPanel.add(certCard);
        keyMetricsPanel.add(bomCard);
        keyMetricsPanel.add(orderCard);
        
        JPanel contentWrapper = new JPanel(new BorderLayout());
        contentWrapper.setOpaque(false);
        contentWrapper.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(StyleManager.BORDER_LIGHT),
            " 详细功能面板 ",
            TitledBorder.LEFT,
            TitledBorder.TOP,
            StyleManager.FONT_HEADER,
            StyleManager.TEXT_PRIMARY
        ));
        contentWrapper.add(mainContentPanel, BorderLayout.CENTER);
        
        centerPanel.add(keyMetricsPanel, BorderLayout.NORTH);
        centerPanel.add(contentWrapper, BorderLayout.CENTER);
        
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15));
        bottomPanel.setBackground(StyleManager.BG_MAIN);
        bottomPanel.setPreferredSize(new Dimension(0, 160));
        
        JScrollPane logScrollPane = new JScrollPane(eventLogTextArea);
        logScrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(StyleManager.BORDER_LIGHT),
            " 实时事件日志 ",
            TitledBorder.LEFT,
            TitledBorder.TOP,
            StyleManager.FONT_HEADER,
            StyleManager.TEXT_PRIMARY
        ));
        logScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        logScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        
        bottomPanel.add(logScrollPane, BorderLayout.CENTER);
        
        add(topPanel, BorderLayout.NORTH);
        add(leftPanel, BorderLayout.WEST);
        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }
    
    private TitledBorder createTitledBorder(String title) {
        TitledBorder border = BorderFactory.createTitledBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 200)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
            ),
            " " + title + " "
        );
        border.setTitleFont(StyleManager.FONT_HEADER);
        border.setTitleColor(StyleManager.TEXT_PRIMARY);
        border.setTitleJustification(TitledBorder.LEFT);
        return border;
    }
    
    private JPanel createInfoPanel(String label, JLabel value, Color valueColor) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        
        JLabel titleLabel = new JLabel(label);
        titleLabel.setFont(new Font("Microsoft YaHei", Font.PLAIN, 11));
        titleLabel.setForeground(StyleManager.TEXT_PRIMARY);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        value.setForeground(valueColor);
        value.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        panel.add(titleLabel);
        panel.add(value);
        
        return panel;
    }
    
    private JPanel createMetricCard(String title, JProgressBar progressBar, JLabel stageLabel, Color accentColor) {
        JPanel card = new JPanel(new BorderLayout(8, 8));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 220)),
            BorderFactory.createEmptyBorder(12, 15, 12, 15)
        ));
        card.setBackground(Color.WHITE);
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 14));
        titleLabel.setForeground(StyleManager.TEXT_PRIMARY);
        
        progressBar.setForeground(accentColor);
        progressBar.setBackground(new Color(230, 230, 240));
        
        stageLabel.setForeground(StyleManager.TEXT_PRIMARY);
        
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
        JPanel card = new JPanel(new BorderLayout(8, 8));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 220)),
            BorderFactory.createEmptyBorder(12, 15, 12, 15)
        ));
        card.setBackground(bgColor);
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 14));
        titleLabel.setForeground(StyleManager.TEXT_PRIMARY);
        
        card.add(titleLabel, BorderLayout.NORTH);
        card.add(statusLabel, BorderLayout.CENTER);
        
        return card;
    }
    
    private JPanel createDualStatusCard(String title1, JLabel label1, String title2, JLabel label2, Color bgColor) {
        JPanel card = new JPanel(new GridLayout(2, 2, 10, 8));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 220)),
            BorderFactory.createEmptyBorder(12, 15, 12, 15)
        ));
        card.setBackground(bgColor);
        
        JLabel title1Label = new JLabel(title1);
        title1Label.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
        title1Label.setForeground(StyleManager.TEXT_PRIMARY);
        
        JLabel title2Label = new JLabel(title2);
        title2Label.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
        title2Label.setForeground(StyleManager.TEXT_PRIMARY);
        
        card.add(title1Label);
        card.add(title2Label);
        card.add(label1);
        card.add(label2);
        
        return card;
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
        
        timeLabel.setText("第 " + currentDay + " 天 / " + maxDays + " 天");
        
        double money = gameState.getMoney();
        moneyLabel.setText(String.format("%,.0f 元", money));
        moneyLabel.setForeground(StyleManager.getMoneyColor(money, 100000, 500000));
        
        double burnRate = gameState.getFinanceSystem().calculateBurnRate();
        burnRateLabel.setText(String.format("%,.0f 元/天", burnRate));
        
        int daysUntilInsolvency = gameState.getFinanceSystem().getDaysUntilInsolvency();
        if (daysUntilInsolvency == Integer.MAX_VALUE) {
            daysLeftLabel.setText("资金充足");
            daysLeftLabel.setForeground(StyleManager.TEXT_SUCCESS);
        } else {
            daysLeftLabel.setText("约 " + daysUntilInsolvency + " 天");
            daysLeftLabel.setForeground(StyleManager.getDaysColor(daysUntilInsolvency, 30, 90));
        }
        
        double rndProgress = gameState.getRndSystem().getOverallProgressPercentage();
        double certProgress = gameState.getCertificationSystem().getOverallProgressPercentage();
        double overallProgress = (rndProgress + certProgress) / 2;
        
        overallProgressBar.setValue((int) Math.round(overallProgress));
        overallProgressBar.setString(String.format("%.1f%%", overallProgress));
        overallProgressBar.setForeground(StyleManager.getProgressColor(overallProgress));
        
        rndProgressBar.setValue((int) Math.round(rndProgress));
        rndProgressBar.setString(String.format("%.1f%%", rndProgress));
        rndProgressBar.setForeground(StyleManager.PROGRESS_BLUE);
        
        if (gameState.getRndSystem().isAllStagesComplete()) {
            rndStageLabel.setText("全部完成 ✓");
            rndStageLabel.setForeground(StyleManager.TEXT_SUCCESS);
        } else if (gameState.getRndSystem().isRndInProgress()) {
            rndStageLabel.setText("进行中: " + gameState.getRndSystem().getCurrentStage().getName());
            rndStageLabel.setForeground(StyleManager.TEXT_PRIMARY);
        } else {
            rndStageLabel.setText("待开始: " + (gameState.getRndSystem().getCurrentStage() != null ? 
                gameState.getRndSystem().getCurrentStage().getName() : "-"));
            rndStageLabel.setForeground(StyleManager.TEXT_PRIMARY);
        }
        
        certProgressBar.setValue((int) Math.round(certProgress));
        certProgressBar.setString(String.format("%.1f%%", certProgress));
        certProgressBar.setForeground(StyleManager.PROGRESS_GREEN);
        
        if (!gameState.getRndSystem().isAllStagesComplete()) {
            certStageLabel.setText("需先完成研发");
            certStageLabel.setForeground(StyleManager.TEXT_PRIMARY);
        } else if (gameState.getCertificationSystem().isFullyCertified()) {
            certStageLabel.setText("全部完成 ✓");
            certStageLabel.setForeground(StyleManager.TEXT_SUCCESS);
        } else if (gameState.getCertificationSystem().isCertificationInProgress()) {
            certStageLabel.setText("进行中: " + gameState.getCertificationSystem().getCurrentStage().getName());
            certStageLabel.setForeground(StyleManager.TEXT_PRIMARY);
        } else {
            certStageLabel.setText("待申请: " + (gameState.getCertificationSystem().getCurrentStage() != null ? 
                gameState.getCertificationSystem().getCurrentStage().getName() : "-"));
            certStageLabel.setForeground(StyleManager.TEXT_PRIMARY);
        }
        
        boolean bomFulfilled = gameState.getBom().isFulfilledByInventory(gameState.getInventory());
        if (bomFulfilled) {
            bomStatusLabel.setText("已配齐 ✓");
            bomStatusLabel.setForeground(StyleManager.TEXT_SUCCESS);
        } else {
            bomStatusLabel.setText("物料不足 ✗");
            bomStatusLabel.setForeground(StyleManager.TEXT_DANGER);
        }
        
        long pendingCount = gameState.getPurchaseOrders().stream()
            .filter(o -> "PENDING".equals(o.getStatus())).count();
        pendingOrdersLabel.setText(pendingCount + " 个");
        pendingOrdersLabel.setForeground(StyleManager.TEXT_PRIMARY);
        
        double inventoryValue = gameState.getInventory().getTotalInventoryValue();
        inventoryValueLabel.setText(String.format("%,.0f 元", inventoryValue));
        inventoryValueLabel.setForeground(StyleManager.TEXT_PRIMARY);
        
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
        
        StringBuilder logBuilder = new StringBuilder();
        for (String event : gameState.getEventLog()) {
            logBuilder.append(event).append("\n");
            logBuilder.append("────────────────────────────────────────\n");
        }
        eventLogTextArea.setText(logBuilder.toString());
        eventLogTextArea.setCaretPosition(0);
        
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
