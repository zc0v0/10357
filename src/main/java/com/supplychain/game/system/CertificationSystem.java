package com.supplychain.game.system;

import com.supplychain.game.GameState;

import java.util.ArrayList;
import java.util.List;

public class CertificationSystem {
    private GameState gameState;
    
    private List<CertificationStage> stages;
    private int currentStageIndex;
    private int currentProgress;
    private boolean certificationInProgress;
    private double dailyCost;

    public CertificationSystem(GameState gameState) {
        this.gameState = gameState;
        this.stages = new ArrayList<>();
        this.currentStageIndex = 0;
        this.currentProgress = 0;
        this.certificationInProgress = false;
        this.dailyCost = 20000.0;
        
        initializeStages();
    }
    
    private void initializeStages() {
        stages.add(new CertificationStage("ISO 13485质量管理体系认证", "医疗器械质量管理体系标准", 60, 1, 100000.0));
        stages.add(new CertificationStage("CE认证", "欧盟市场准入认证", 90, 1, 150000.0));
        stages.add(new CertificationStage("FDA 510(k)认证", "美国FDA医疗器械认证", 120, 1, 200000.0));
        stages.add(new CertificationStage("NMPA注册", "中国医疗器械注册审批", 180, 1, 250000.0));
    }
    
    public boolean canStartCertification() {
        if (!gameState.getRndSystem().isAllStagesComplete()) {
            return false;
        }
        if (currentStageIndex >= stages.size()) {
            return false;
        }
        if (certificationInProgress) {
            return false;
        }
        
        CertificationStage stage = stages.get(currentStageIndex);
        return gameState.getMoney() >= stage.getApplicationFee();
    }
    
    public void startCurrentStage() {
        if (!canStartCertification()) {
            return;
        }
        
        CertificationStage stage = stages.get(currentStageIndex);
        gameState.setMoney(gameState.getMoney() - stage.getApplicationFee());
        
        this.certificationInProgress = true;
        this.currentProgress = 0;
        gameState.addEventLog("开始认证阶段：" + stage.getName() + "，申请费用：" + String.format("%.0f", stage.getApplicationFee()) + "元");
    }
    
    public void advanceProgress() {
        if (!certificationInProgress || currentStageIndex >= stages.size()) {
            return;
        }
        
        CertificationStage stage = stages.get(currentStageIndex);
        currentProgress += stage.getDailyProgress();
        
        if (currentProgress >= stage.getTotalDays()) {
            completeCurrentStage();
        }
    }
    
    private void completeCurrentStage() {
        CertificationStage stage = stages.get(currentStageIndex);
        currentStageIndex++;
        currentProgress = 0;
        certificationInProgress = false;
        
        gameState.addEventLog("完成认证阶段：" + stage.getName());
        
        if (currentStageIndex >= stages.size()) {
            gameState.addEventLog("恭喜！所有认证阶段完成！产品可以正式投产！");
        }
    }
    
    public void expediteCurrentCertification() {
        if (certificationInProgress) {
            currentProgress += 10;
            gameState.addEventLog("认证加急：进度增加10天");
            
            CertificationStage stage = stages.get(currentStageIndex);
            if (currentProgress >= stage.getTotalDays()) {
                completeCurrentStage();
            }
        }
    }
    
    public CertificationStage getCurrentStage() {
        if (currentStageIndex < stages.size()) {
            return stages.get(currentStageIndex);
        }
        return null;
    }
    
    public double getProgressPercentage() {
        if (currentStageIndex >= stages.size()) {
            return 100.0;
        }
        
        CertificationStage stage = stages.get(currentStageIndex);
        return (double) currentProgress / stage.getTotalDays() * 100;
    }
    
    public double getOverallProgressPercentage() {
        if (stages.isEmpty()) {
            return 0.0;
        }
        
        int totalDays = 0;
        int completedDays = 0;
        
        for (int i = 0; i < stages.size(); i++) {
            CertificationStage stage = stages.get(i);
            totalDays += stage.getTotalDays();
            
            if (i < currentStageIndex) {
                completedDays += stage.getTotalDays();
            } else if (i == currentStageIndex) {
                completedDays += Math.min(currentProgress, stage.getTotalDays());
            }
        }
        
        return (double) completedDays / totalDays * 100;
    }
    
    public boolean isFullyCertified() {
        return currentStageIndex >= stages.size();
    }

    public List<CertificationStage> getStages() {
        return stages;
    }

    public int getCurrentStageIndex() {
        return currentStageIndex;
    }

    public int getCurrentProgress() {
        return currentProgress;
    }

    public boolean isCertificationInProgress() {
        return certificationInProgress;
    }

    public double getDailyCost() {
        return dailyCost;
    }
    
    public static class CertificationStage {
        private String name;
        private String description;
        private int totalDays;
        private int dailyProgress;
        private double applicationFee;

        public CertificationStage(String name, String description, int totalDays, int dailyProgress, double applicationFee) {
            this.name = name;
            this.description = description;
            this.totalDays = totalDays;
            this.dailyProgress = dailyProgress;
            this.applicationFee = applicationFee;
        }

        public String getName() {
            return name;
        }

        public String getDescription() {
            return description;
        }

        public int getTotalDays() {
            return totalDays;
        }

        public int getDailyProgress() {
            return dailyProgress;
        }

        public double getApplicationFee() {
            return applicationFee;
        }
    }
}
