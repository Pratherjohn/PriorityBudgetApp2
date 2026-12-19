package com.budget;

public class PriorityExpense extends AbstractBudgetItem implements Comparable<PriorityExpense> {
    private final BudgetPriority priority;

    public PriorityExpense(String name, double amount, BudgetPriority priority) {
        super(name, amount);
        this.priority = priority;
    }

    @Override
    public BudgetPriority BudgetPriority() {
        return priority;
    }

    @Override
    public String getCategorySummary() {
        return priority.getLabel() + " - " + name + ": $" + String.format("%.2f", amount);
    }

    @Override
    public String toFileString() {
        return name.replace("|", "") + "|" + amount + "|" + priority.name();
    }

    @Override
    public int compareTo(PriorityExpense other) {
        return Integer.compare(this.priority.getRank(), other.priority.getRank());
    }
}




