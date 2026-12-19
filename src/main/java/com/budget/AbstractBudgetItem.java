package com.budget;

public abstract class AbstractBudgetItem implements Budgetable {
    protected String name;
    protected double amount;

    public AbstractBudgetItem(String name, double amount) {
        this.name = name;
        this.amount = Math.max(0.0, amount);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getAmount() {
        return amount;
    }

    @Override
    public BudgetPriority BudgetPriority() {
        return null;
    }

    public abstract String getCategorySummary();
}



