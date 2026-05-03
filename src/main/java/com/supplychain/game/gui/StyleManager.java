package com.supplychain.game.gui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class StyleManager {
    
    // ========== 背景颜色 ==========
    public static final Color BG_MAIN = new Color(250, 250, 252);
    public static final Color BG_PANEL = new Color(255, 255, 255);
    public static final Color BG_HEADER = new Color(226, 232, 240);
    public static final Color BG_STATUS = new Color(248, 250, 252);
    public static final Color BG_HIGHLIGHT = new Color(254, 249, 195);
    public static final Color BG_DANGER = new Color(254, 226, 226);
    public static final Color BG_SUCCESS = new Color(220, 252, 231);
    public static final Color BG_WARNING = new Color(255, 251, 235);
    public static final Color BG_INFO = new Color(224, 242, 254);
    
    // ========== 文本颜色 ==========
    public static final Color TEXT_PRIMARY = new Color(15, 23, 42);
    public static final Color TEXT_SECONDARY = new Color(71, 85, 105);
    public static final Color TEXT_MUTED = new Color(100, 116, 139);
    public static final Color TEXT_DANGER = new Color(220, 38, 38);
    public static final Color TEXT_SUCCESS = new Color(22, 163, 74);
    public static final Color TEXT_WARNING = new Color(245, 158, 11);
    public static final Color TEXT_INFO = new Color(37, 99, 235);
    public static final Color TEXT_ON_DARK = Color.WHITE;
    
    // ========== 边框颜色 ==========
    public static final Color BORDER_LIGHT = new Color(226, 232, 240);
    public static final Color BORDER_MEDIUM = new Color(203, 213, 225);
    public static final Color BORDER_DANGER = new Color(248, 113, 113);
    public static final Color BORDER_SUCCESS = new Color(74, 222, 128);
    public static final Color BORDER_WARNING = new Color(251, 191, 36);
    public static final Color BORDER_INFO = new Color(96, 165, 250);
    
    // ========== 进度条颜色 ==========
    public static final Color PROGRESS_GREEN = new Color(34, 197, 94);
    public static final Color PROGRESS_BLUE = new Color(59, 130, 246);
    public static final Color PROGRESS_ORANGE = new Color(249, 115, 22);
    public static final Color PROGRESS_RED = new Color(239, 68, 68);
    public static final Color PROGRESS_PURPLE = new Color(168, 85, 247);
    
    // ========== 按钮颜色 ==========
    public static final Color BTN_PRIMARY_BG = new Color(59, 130, 246);
    public static final Color BTN_PRIMARY_FG = Color.WHITE;
    public static final Color BTN_SUCCESS_BG = new Color(34, 197, 94);
    public static final Color BTN_SUCCESS_FG = Color.WHITE;
    public static final Color BTN_WARNING_BG = new Color(249, 115, 22);
    public static final Color BTN_WARNING_FG = Color.WHITE;
    public static final Color BTN_DANGER_BG = new Color(239, 68, 68);
    public static final Color BTN_DANGER_FG = Color.WHITE;
    public static final Color BTN_DISABLED_BG = new Color(156, 163, 175);
    public static final Color BTN_DISABLED_FG = new Color(75, 85, 99);
    
    // ========== 字体 ==========
    public static final Font FONT_DEFAULT = new Font("Microsoft YaHei", Font.PLAIN, 12);
    public static final Font FONT_TITLE = new Font("Microsoft YaHei", Font.BOLD, 18);
    public static final Font FONT_SUBTITLE = new Font("Microsoft YaHei", Font.BOLD, 14);
    public static final Font FONT_HEADER = new Font("Microsoft YaHei", Font.BOLD, 12);
    public static final Font FONT_MONO = new Font("Consolas", Font.PLAIN, 12);
    public static final Font FONT_LARGE = new Font("Microsoft YaHei", Font.BOLD, 20);
    public static final Font FONT_SMALL = new Font("Microsoft YaHei", Font.PLAIN, 11);
    
    // ========== 工具方法 ==========
    
    public static Color getProgressColor(double percentage) {
        if (percentage >= 80) {
            return PROGRESS_GREEN;
        } else if (percentage >= 50) {
            return PROGRESS_BLUE;
        } else if (percentage >= 25) {
            return PROGRESS_ORANGE;
        } else {
            return PROGRESS_RED;
        }
    }
    
    public static Color getStatusColor(boolean success, boolean warning) {
        if (success) {
            return TEXT_SUCCESS;
        } else if (warning) {
            return TEXT_WARNING;
        } else {
            return TEXT_DANGER;
        }
    }
    
    public static Color getMoneyColor(double money, double thresholdLow, double thresholdHigh) {
        if (money < thresholdLow) {
            return TEXT_DANGER;
        } else if (money < thresholdHigh) {
            return TEXT_WARNING;
        } else {
            return TEXT_SUCCESS;
        }
    }
    
    public static Color getDaysColor(int days, int thresholdLow, int thresholdHigh) {
        if (days < thresholdLow) {
            return TEXT_DANGER;
        } else if (days < thresholdHigh) {
            return TEXT_WARNING;
        } else {
            return TEXT_SUCCESS;
        }
    }
    
    public static void styleButton(JButton button, Color bgColor, Color fgColor) {
        button.setBackground(bgColor);
        button.setForeground(fgColor);
        button.setFont(FONT_HEADER);
        button.setFocusPainted(false);
        button.setBorderPainted(true);
        button.setOpaque(true);
    }
    
    public static void stylePrimaryButton(JButton button) {
        styleButton(button, BTN_PRIMARY_BG, BTN_PRIMARY_FG);
    }
    
    public static void styleSuccessButton(JButton button) {
        styleButton(button, BTN_SUCCESS_BG, BTN_SUCCESS_FG);
    }
    
    public static void styleWarningButton(JButton button) {
        styleButton(button, BTN_WARNING_BG, BTN_WARNING_FG);
    }
    
    public static void styleDangerButton(JButton button) {
        styleButton(button, BTN_DANGER_BG, BTN_DANGER_FG);
    }
    
    public static void styleLabel(JLabel label, Font font, Color fgColor) {
        label.setFont(font);
        label.setForeground(fgColor);
    }
    
    public static void styleTitleLabel(JLabel label) {
        styleLabel(label, FONT_TITLE, TEXT_PRIMARY);
    }
    
    public static void styleSubtitleLabel(JLabel label) {
        styleLabel(label, FONT_SUBTITLE, TEXT_PRIMARY);
    }
    
    public static void styleHeaderLabel(JLabel label) {
        styleLabel(label, FONT_HEADER, TEXT_PRIMARY);
    }
    
    public static void styleDefaultLabel(JLabel label) {
        styleLabel(label, FONT_DEFAULT, TEXT_PRIMARY);
    }
    
    public static void styleSecondaryLabel(JLabel label) {
        styleLabel(label, FONT_DEFAULT, TEXT_SECONDARY);
    }
    
    public static void styleMutedLabel(JLabel label) {
        styleLabel(label, FONT_SMALL, TEXT_MUTED);
    }
    
    public static TitledBorder createTitledBorder(String title) {
        TitledBorder border = BorderFactory.createTitledBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_LIGHT),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
            ),
            title
        );
        border.setTitleFont(FONT_HEADER);
        border.setTitleColor(TEXT_PRIMARY);
        return border;
    }
    
    public static TitledBorder createTitledBorder(String title, Color titleColor) {
        TitledBorder border = BorderFactory.createTitledBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_LIGHT),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
            ),
            title
        );
        border.setTitleFont(FONT_HEADER);
        border.setTitleColor(titleColor);
        return border;
    }
}
