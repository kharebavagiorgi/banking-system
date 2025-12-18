package com.solvd.banking.logic;

public class LoyaltyPoints {
    private int points = 0;

    public void addPoints(int p) {
        if (p < 0) {
            throw new IllegalArgumentException("Points cannot be negative!");
        }
        this.points += p;
    }

    public String getTier() {
        return points > 1000 ? "GOLD" : "SILVER";
    }

    public int getPoints() {
        return points;
    }
}
