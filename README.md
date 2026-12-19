Priority based Budgeting web Application

 This java web application implements a priority based budgeting system using Jakarta 
Servlets, JSP, and object-oriented design. Expenses are categorized via the BudgetPriority enum into Essential, Savings, and Lifestyle tiers, automatically sorting items so critical obligations are funded first. BudgetManager calculates totals and remaining balances, while FileStorageServices automatically saves and loads user budget data to a local text file. (user_budget_data.txt).

                            How to use
Run MVN jetty: run and open http://localhost:8080/budget.

Enter your total monthly income, add expenses with assigned priority levels, and review your sorted breakdown and remaining balance. Click Reset budget to clear saved data.s