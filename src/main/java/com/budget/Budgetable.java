package com.budget;

public interface Budgetable {
    String getName();

    double getAmount();

    default BudgetPriority BudgetPriority() {
        return null;
    }

    String toFileString();
}

