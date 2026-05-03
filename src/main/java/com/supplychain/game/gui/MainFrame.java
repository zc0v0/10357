package com.supplychain.game.gui;

import com.supplychain.game.GameState;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainFrame extends JFrame {
    private GameState gameState;
    
    private JLabel timeLabel;
    private JLabel moneyLabel;
    private JLabel burnRateLabel;
    private JLabel daysLeftLabel;
    private JProgressBar overallProgressBar;
    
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
        setSize(1400, 900);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(1200, 700));
        
        initializeComponents();
        layoutComponents();
        updateDisplay();
    }
    
    private void initializeComponents() {
        timeLabel = new JLabel();
        timeLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 14));
        
        moneyLabel = new JLabel();
        moneyLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 14));
        moneyLabel.setForeground(new Color(0, 128, 0));
        
        burnRateLabel = new JLabel();
        burnRateLabel.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
        
        daysLeftLabel = new JLabel();
        daysLeftLabel.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
        
        overallProgressBar = new JProgressBar(0, 100);
        overallProgressBar.setStringPainted(true);
        overallProgressBar.setPreferredSize(new Dimension(200, 25));
        
        cardLayout = new CardLayout();
        mainContentPanel = new JPanel(cardLayout);
        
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
    }
    
    private void layoutComponents() {
        setLayout(new BorderLayout());
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        topPanel.setBackground(new Color(240, 240, 250));
        
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 5));
        statusPanel.setOpaque(false);
        
        statusPanel.add(new JLabel("时间:"));
        statusPanel.add(timeLabel);
        
        statusPanel.add(Box.createHorizontalStrut(20));
        statusPanel.add(new JLabel("资金:"));
        statusPanel.add(moneyLabel);
        
        statusPanel.add(Box.createHorizontalStrut(20));
        statusPanel.add(burnRateLabel);
        
        statusPanel.add(Box.createHorizontalStrut(20));
        statusPanel.add(daysLeftLabel);
        
        JPanel progressPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        progressPanel.setOpaque(false);
        progressPanel.add(new JLabel("整体进度:"));
        progressPanel.add(overallProgressBar);
        
        JButton nextDayButton = new JButton("下一天 (1天)");
        nextDayButton.setFont(new Font("Microsoft YaHei", Font.BOLD, 12));
        nextDayButton.setBackground(new Color(70, 130, 180));
        nextDayButton.setForeground(Color.WHITE);
        nextDayButton.setFocusPainted(false);
        nextDayButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                advanceDays(1);
            }
        });
        
        JButton nextWeekButton = new JButton("下一周 (7天)");
        nextWeekButton.setFont(new Font("Microsoft YaHei", Font.BOLD, 12));
        nextWeekButton.setBackground(new Color(60, 179, 113));
        nextWeekButton.setForeground(Color.WHITE);
        nextWeekButton.setFocusPainted(false);
        nextWeekButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                advanceDays(7);
            }
        });
        
        JButton nextMonthButton = new JButton("下一月 (30天)");
        nextMonthButton.setFont(new Font("Microsoft YaHei", Font.BOLD, 12));
        nextMonthButton.setBackground(new Color(255, 140, 0));
        nextMonthButton.setForeground(Color.WHITE);
        nextMonthButton.setFocusPainted(false);
        nextMonthButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                advanceDays(30);
            }
        });
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        buttonPanel.setOpaque(false);
        buttonPanel.add(nextDayButton);
        buttonPanel.add(nextWeekButton);
        buttonPanel.add(nextMonthButton);
        
        topPanel.add(statusPanel, BorderLayout.WEST);
        topPanel.add(progressPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.EAST);
        
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);
        toolBar.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        addToolbarButton(toolBar, "仪表盘", "Dashboard");
        addToolbarButton(toolBar, "采购系统", "Procurement");
        addToolbarButton(toolBar, "BOM管理", "BOM");
        addToolbarButton(toolBar, "库存管理", "Inventory");
        addToolbarButton(toolBar, "研发进度", "RnD");
        addToolbarButton(toolBar, "认证系统", "Certification");
        addToolbarButton(toolBar, "事件日志", "EventLog");
        
        JPanel northPanel = new JPanel(new BorderLayout());
        northPanel.add(topPanel, BorderLayout.NORTH);
        northPanel.add(toolBar, BorderLayout.SOUTH);
        
        add(northPanel, BorderLayout.NORTH);
        add(mainContentPanel, BorderLayout.CENTER);
    }
    
    private void addToolbarButton(JToolBar toolBar, String text, String cardName) {
        JButton button = new JButton(text);
        button.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
        button.setFocusPainted(false);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainContentPanel, cardName);
                updateDisplay();
            }
        });
        toolBar.add(button);
        toolBar.addSeparator();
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
    
    private void showGameOver() {
        String message;
        if (gameState.isVictory()) {
            message = "恭喜！你成功完成了高端医疗器械的所有认证！\n\n" +
                     "项目总用时：" + gameState.getCurrentDay() + "天\n" +
                     "剩余资金：" + String.format("%.0f", gameState.getMoney()) + "元\n\n" +
                     "项目大获成功！";
            JOptionPane.showMessageDialog(this, message, "项目成功！", JOptionPane.INFORMATION_MESSAGE);
        } else {
            if (gameState.getMoney() < 0) {
                message = "资金链断裂！项目失败！\n\n" +
                         "资金耗尽于第" + gameState.getCurrentDay() + "天\n" +
                         "未能完成项目，公司破产！";
            } else {
                message = "时间耗尽！项目失败！\n\n" +
                         "未能在" + gameState.getMaxDays() + "天内完成所有认证\n" +
                         "市场机会已失，项目终止！";
            }
            JOptionPane.showMessageDialog(this, message, "项目失败", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void updateDisplay() {
        int currentDay = gameState.getCurrentDay();
        int maxDays = gameState.getMaxDays();
        int daysRemaining = maxDays - currentDay;
        
        timeLabel.setText("第 " + currentDay + " 天 / 共 " + maxDays + " 天");
        timeLabel.setForeground(daysRemaining < 90 ? Color.RED : Color.BLACK);
        
        double money = gameState.getMoney();
        moneyLabel.setText(String.format("%.0f 元", money));
        moneyLabel.setForeground(money < 100000 ? Color.RED : new Color(0, 128, 0));
        
        double burnRate = gameState.getFinanceSystem().calculateBurnRate();
        int daysUntilInsolvency = gameState.getFinanceSystem().getDaysUntilInsolvency();
        
        burnRateLabel.setText("日消耗: " + String.format("%.0f", burnRate) + "元/天");
        
        if (daysUntilInsolvency < 30) {
            daysLeftLabel.setText("资金预警: 约 " + daysUntilInsolvency + " 天耗尽");
            daysLeftLabel.setForeground(Color.RED);
        } else if (daysUntilInsolvency < 90) {
            daysLeftLabel.setText("资金剩余: 约 " + daysUntilInsolvency + " 天");
            daysLeftLabel.setForeground(Color.ORANGE);
        } else {
            daysLeftLabel.setText("资金充足");
            daysLeftLabel.setForeground(new Color(0, 128, 0));
        }
        
        double rndProgress = gameState.getRndSystem().getOverallProgressPercentage();
        double certProgress = gameState.getCertificationSystem().getOverallProgressPercentage();
        double overallProgress = (rndProgress + certProgress) / 2;
        
        overallProgressBar.setValue((int) Math.round(overallProgress));
        overallProgressBar.setString(String.format("%.1f%%", overallProgress));
        
        Color progressColor;
        if (overallProgress >= 80) {
            progressColor = new Color(60, 179, 113);
        } else if (overallProgress >= 50) {
            progressColor = new Color(70, 130, 180);
        } else if (overallProgress >= 25) {
            progressColor = new Color(255, 165, 0);
        } else {
            progressColor = new Color(255, 69, 0);
        }
        overallProgressBar.setForeground(progressColor);
        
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
