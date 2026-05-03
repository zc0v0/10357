package com.supplychain.game.gui;

import com.supplychain.game.GameState;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class EventLogPanel extends JPanel {
    private GameState gameState;
    private MainFrame mainFrame;
    
    private JTextArea eventLogTextArea;
    private JLabel eventCountLabel;

    public EventLogPanel(GameState gameState, MainFrame mainFrame) {
        this.gameState = gameState;
        this.mainFrame = mainFrame;
        
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        initializeComponents();
        layoutComponents();
    }
    
    private void initializeComponents() {
        eventLogTextArea = new JTextArea();
        eventLogTextArea.setEditable(false);
        eventLogTextArea.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
        eventLogTextArea.setLineWrap(true);
        eventLogTextArea.setWrapStyleWord(true);
        
        eventCountLabel = new JLabel();
        eventCountLabel.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
    }
    
    private void layoutComponents() {
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        topPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), 
            "事件日志统计", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Microsoft YaHei", Font.BOLD, 12),
            new Color(70, 130, 180)
        ));
        
        topPanel.add(new JLabel("事件总数:"));
        topPanel.add(eventCountLabel);
        
        JScrollPane logScrollPane = new JScrollPane(eventLogTextArea);
        logScrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), 
            "事件日志", 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Microsoft YaHei", Font.BOLD, 12),
            new Color(60, 179, 113)
        ));
        
        add(topPanel, BorderLayout.NORTH);
        add(logScrollPane, BorderLayout.CENTER);
    }
    
    public void updateDisplay() {
        eventCountLabel.setText(String.valueOf(gameState.getEventLog().size()));
        
        StringBuilder sb = new StringBuilder();
        for (String event : gameState.getEventLog()) {
            sb.append(event).append("\n");
            sb.append("────────────────────────────────────────\n");
        }
        
        if (gameState.getEventLog().isEmpty()) {
            sb.append("暂无事件记录");
        }
        
        eventLogTextArea.setText(sb.toString());
        eventLogTextArea.setCaretPosition(0);
    }
}
