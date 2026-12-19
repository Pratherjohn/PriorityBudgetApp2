package com.budget;

public enum BudgetPriority {
    ESSENTIAL(1, "Essential (Needs)"),
    HIGH(2, "High Priority"),
    MEDIUM(3, "Medium Priority"),
    LOW(4, "Low Priority (Wants)");

    private final int rank;
    private final String label;

    BudgetPriority(int rank, String label) {
        this.rank = rank;
        this.label = label;
    }

    public int getRank() {
        return rank;
    }

    public String getLabel() {
        return label;
    }

}
