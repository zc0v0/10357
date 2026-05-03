package com.supplychain.game.system;

import com.supplychain.game.GameState;

import java.util.ArrayList;
import java.util.List;

public class RnDSystem {
    private GameState gameState;
    
    private List<RnDStage> stages;
    private int currentStageIndex;
    private int currentProgress;
    private boolean rndInProgress;
    private double dailyCost;

    public RnDSystem(GameState gameState) {
        this.gameState = gameState;
        this.stages = new ArrayList<>();
        this.currentStageIndex = 0;
        this.currentProgress = 0;
        this.rndInProgress = false;
        this.dailyCost = 15000.0;
        
        initializeStages();
    }
    
    private void initializeStages() {
        stages.add(new RnDStage("概念设计", "确定产品规格和技术路线", 30, 1));
        stages.add(new RnDStage("详细设计", "完成工程图纸和技术文档", 45, 1));
        stages.add(new RnDStage("原型制造", "需要BOM物料齐全才能进行", 60, 2));
        stages.add(new RnDStage("实验室测试", "内部性能验证测试", 40, 1));
        stages.add(new RnDStage("临床预试验", "小规模临床验证", 90, 3));
    }
    
    public boolean canStartStage() {
        if (currentStageIndex >= stages.size()) {
            return false;
        }
        
        RnDStage stage = stages.get(currentStageIndex);
        if ("原型制造".equals(stage.getName())) {
            return gameState.getBom().isFulfilledByInventory(gameState.getInventory());
        }
        return true;
    }
    
    public void startCurrentStage() {
        if (!canStartStage()) {
            return;
        }
        
        this.rndInProgress = true;
        this.currentProgress = 0;
        gameState.addEventLog("开始研发阶段：" + getCurrentStage().getName());
    }
    
    public void advanceProgress() {
        if (!rndInProgress || currentStageIndex >= stages.size()) {
            return;
        }
        
        RnDStage stage = stages.get(currentStageIndex);
        currentProgress += stage.getDailyProgress();
        
        if (currentProgress >= stage.getTotalDays()) {
            completeCurrentStage();
        }
    }
    
    private void completeCurrentStage() {
        RnDStage stage = stages.get(currentStageIndex);
        currentStageIndex++;
        currentProgress = 0;
        rndInProgress = false;
        
        gameState.addEventLog("完成研发阶段：" + stage.getName());
        
        if (currentStageIndex >= stages.size()) {
            gameState.addEventLog("所有研发阶段完成！可以开始认证流程。");
        }
    }
    
    public void accelerateProgress(int days) {
        if (rndInProgress) {
            currentProgress += days;
            gameState.addEventLog("研发加速：进度增加" + days + "天");
            
            RnDStage stage = stages.get(currentStageIndex);
            if (currentProgress >= stage.getTotalDays()) {
                completeCurrentStage();
            }
        }
    }
    
    public RnDStage getCurrentStage() {
        if (currentStageIndex < stages.size()) {
            return stages.get(currentStageIndex);
        }
        return null;
    }
    
    public double getProgressPercentage() {
        if (currentStageIndex >= stages.size()) {
            return 100.0;
        }
        
        RnDStage stage = stages.get(currentStageIndex);
        return (double) currentProgress / stage.getTotalDays() * 100;
    }
    
    public double getOverallProgressPercentage() {
        if (stages.isEmpty()) {
            return 0.0;
        }
        
        int totalDays = 0;
        int completedDays = 0;
        
        for (int i = 0; i < stages.size(); i++) {
            RnDStage stage = stages.get(i);
            totalDays += stage.getTotalDays();
            
            if (i < currentStageIndex) {
                completedDays += stage.getTotalDays();
            } else if (i == currentStageIndex) {
                completedDays += Math.min(currentProgress, stage.getTotalDays());
            }
        }
        
        return (double) completedDays / totalDays * 100;
    }
    
    public boolean isAllStagesComplete() {
        return currentStageIndex >= stages.size();
    }

    public List<RnDStage> getStages() {
        return stages;
    }

    public int getCurrentStageIndex() {
        return currentStageIndex;
    }

    public int getCurrentProgress() {
        return currentProgress;
    }

    public boolean isRndInProgress() {
        return rndInProgress;
    }

    public double getDailyCost() {
        return dailyCost;
    }
    
    public static class RnDStage {
        private String name;
        private String description;
        private int totalDays;
        private int dailyProgress;

        public RnDStage(String name, String description, int totalDays, int dailyProgress) {
            this.name = name;
            this.description = description;
            this.totalDays = totalDays;
            this.dailyProgress = dailyProgress;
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
    }
}
