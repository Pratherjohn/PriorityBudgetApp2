package com.budget;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BudgetManager {
    private double monthlyIncome;
    private final List<PriorityExpense> expenses;

    public BudgetManager() {
        this.monthlyIncome = 0.0;
        this.expenses = new ArrayList<>();
    }

    public void setMonthlyIncome(double monthlyIncome) {
        this.monthlyIncome = Math.max(0.0, monthlyIncome);
    }

    public double getMonthlyIncome() {
        return monthlyIncome;
    }

    public void addExpense(PriorityExpense expense) {
        expenses.add(expense);
        Collections.sort(expenses);
    }

    public void removeExpense(int index) {
        if (index >= 0 && index < expenses.size()) {
            expenses.remove(index);
        }
    }

    List<PriorityExpense> getExpense() {
        return Collections.unmodifiableList(expenses);
    }

    public double getTotalAllocated() {
        double total = 0.0;
        for (PriorityExpense item : expenses) {
            total += item.getAmount();
        }
        return total;
    }

    public double getRemainingBalance() {
        return monthlyIncome - getTotalAllocated();
    }

    public List<Boolean> getAffordabilityFlags() {
        return null;
    }

    public List<Boolean> checkExpenses(List<PriorityExpense> expenses) {
        double runningBalance = 0.0;
        List<Boolean> flags = new ArrayList<>();
        for (PriorityExpense item : expenses) {
            if (runningBalance >= item.getAmount()) {
                flags.add(true);
                runningBalance -= item.getAmount();
            } else {
                flags.add(false);
            }
        }
        return flags;
    }

    public List<PriorityExpense> getExpenses() {
        return expenses;
    }
}






