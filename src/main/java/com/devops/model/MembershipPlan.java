
package com.devops.model;

public class MembershipPlan {

    private int id;
    private String planName;
    private int durationMonths;
    private double price;
    private String description;

    public MembershipPlan(int id, String planName,
                          int durationMonths, double price,
                          String description) {
        this.id = id;
        this.planName = planName;
        this.durationMonths = durationMonths;
        this.price = price;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public String getPlanName() {
        return planName;
    }

    public int getDurationMonths() {
        return durationMonths;
    }

    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }
}
