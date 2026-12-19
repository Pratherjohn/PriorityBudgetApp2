package com.budget;

import java.io.*;

public class FileStorageService {
    private static final String DATA_DIR = System.getProperty("user.home") + File.separator + "PriorityBudgetData";

    public FileStorageService() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    private File getUserFile(String username) {
        String safeName = username.replaceAll("[^a-zA-Z0-9_-]", "_");
        return new File(DATA_DIR, safeName + "_budget.txt");
    }

    public void saveUserBudget(String username, BudgetManager manager) throws IOException {
        if (username == null || username.trim().isEmpty()) return;
        File file = getUserFile(username.trim());
        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            writer.println("INCOME|" + manager.getMonthlyIncome());
            for (PriorityExpense exp : manager.getExpenses()) {
                writer.println("Expense|" + exp.toFileString());
            }
        }
    }

    public BudgetManager loadUserBudget(String username) throws IOException {
        BudgetManager manager = new BudgetManager();
        if (username == null || username.trim().isEmpty()) return manager;
        File file = getUserFile(username.trim());
        if (!file.exists()) return manager;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 2 && parts[0].equals("INCOME")) {
                    manager.setMonthlyIncome(Double.parseDouble(parts[1]));
                } else if (parts.length == 4 && parts[0].equals("EXPENSE")) {
                    String name = parts[1];
                    double amount = Double.parseDouble(parts[2]);
                    BudgetPriority priority = BudgetPriority.valueOf(parts[3]);
                    manager.addExpense(new PriorityExpense(name, amount, priority));
                }
            }
        }
        return manager;
    }
}
