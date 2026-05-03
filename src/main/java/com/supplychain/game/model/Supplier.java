package com.supplychain.game.model;

public class Supplier {
    private String id;
    private String name;
    private String country;
    private String description;
    private double reliability;
    private double priceMultiplier;
    private int leadTimeDays;
    private int maxDelayDays;
    private boolean isDisrupted;
    private int disruptionDaysRemaining;

    public Supplier(String id, String name, String country, String description, 
                    double reliability, double priceMultiplier, 
                    int leadTimeDays, int maxDelayDays) {
        this.id = id;
        this.name = name;
        this.country = country;
        this.description = description;
        this.reliability = reliability;
        this.priceMultiplier = priceMultiplier;
        this.leadTimeDays = leadTimeDays;
        this.maxDelayDays = maxDelayDays;
        this.isDisrupted = false;
        this.disruptionDaysRemaining = 0;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getReliability() {
        return reliability;
    }

    public void setReliability(double reliability) {
        this.reliability = reliability;
    }

    public double getPriceMultiplier() {
        return priceMultiplier;
    }

    public void setPriceMultiplier(double priceMultiplier) {
        this.priceMultiplier = priceMultiplier;
    }

    public int getLeadTimeDays() {
        return isDisrupted ? leadTimeDays + 14 : leadTimeDays;
    }

    public void setLeadTimeDays(int leadTimeDays) {
        this.leadTimeDays = leadTimeDays;
    }

    public int getMaxDelayDays() {
        return maxDelayDays;
    }

    public void setMaxDelayDays(int maxDelayDays) {
        this.maxDelayDays = maxDelayDays;
    }

    public boolean isDisrupted() {
        return isDisrupted;
    }

    public void setDisrupted(boolean disrupted) {
        isDisrupted = disrupted;
    }

    public int getDisruptionDaysRemaining() {
        return disruptionDaysRemaining;
    }

    public void setDisruptionDaysRemaining(int disruptionDaysRemaining) {
        this.disruptionDaysRemaining = disruptionDaysRemaining;
        this.isDisrupted = disruptionDaysRemaining > 0;
    }
    
    public void decreaseDisruptionDay() {
        if (disruptionDaysRemaining > 0) {
            disruptionDaysRemaining--;
            if (disruptionDaysRemaining == 0) {
                isDisrupted = false;
            }
        }
    }
}