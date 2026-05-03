package com.supplychain.game;

import com.supplychain.game.gui.MainFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            GameState gameState = new GameState();
            MainFrame mainFrame = new MainFrame(gameState);
            mainFrame.setVisible(true);
        });
    }
}