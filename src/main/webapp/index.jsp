<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.budget.*, java.util.List" %>
<%
    BudgetManager manager = (BudgetManager) session.getAttribute("budgetManager");
    if (manager == null {
        response.sendRedirect(request.getContextPath() + "/budget");
        return;
    }
    List<PriorityExpense> expenses = manager.getExpenses();
    List<Boolean> fundedStatus = manager.getFundedStatusList();
<!DOCTYPE html>
<html>
<head>
    <title>Priority-Based Budget App</title>
    <style>
        body { font-family: Arial, sans-serif; max-width: 850px; margin: 30px auto; background: #f4f6f9; color: #333; }
        .card { background: #fff; padding: 20px; border-radius: 8px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); margin-bottom: 20px; }
        h1, h2 { margin-top: 0; color: #1e3a8a; }
        .row { display: flex; gap: 15px; flex-wrap: wrap; align-items: flex-end; }
        .field { display: flex; flex-direction: column; }
        label {font-size: 0.85rem; font-weight: bold; margin-bottom: 4px; }
        input, select, button { padding: 8px 12px; border: 1px solid #ccc; border-radius: 4px; font-size: 0.95rem; }
        button { background: #1e3a8a; color: white; border: none; cursor: pointer; }
        button:hover { background: #1d4ed8; }
        .btn-danger { background: #dc2626; padding: 5px 10px; font-size: 0.85rem; }
        table { width: 100%; border-  collapse: collapse; margin-top: 15px; }
        th, td {padding: 10px; border-bottom: 1px solid #ddd; text-align: left; }
        th {background: #eff6ff; }
        .funded { color: #15803d; font-weight: bold; }
        .unfunded { color: #dc2626; font-weight: bold; }
        .summary-box {display: flex; justify-content: space-between; background: #eff6ff; padding: 15px; border-radius: 6px; font-weight: bold; }
     </style>
  </head>
  <body>

  <div class="card">
      <h1>Priority-Based Budgeting App</h1>
      <form action="budget" method="post" class="row">
          <input type="hidden" name="action" value="loadUser">
          <div class="field">
              <label>Active User Profile</label>
              input type="text" name="username" value="<%= manager.getUsername() %>" required>
          </div>
          <button type="submit">Load / Switch User</button>
      </form>
   </div>

   <div class="card">
       <h2>1. Set Monthly Income</h2>
       <form action="budget" method="post" class="row">
           <input type="hidden" name"action" value="setIncome">
           <div class="field">
               <label>Total Available Budget ($)</label>
               <input type="number" step="0.01" name="income" value="<%= manager.getTotalIncome() %>" required>
            </div>
            <button type="submit">Update Income</button>
       </form>
    </div>

    <div class="card">
        <h2>2. Add Priority Expense</h2>
        <form action="budget" method="post" class="row">
            <input type="hidden" name="action" value="addExpense">
            <div class="field">
                <label>Expense Name</label>
                <input type="text" name="name" placeholder="e.g., Rent, Groceries, Netflix" required>
            </div>
            <div class"field">
                <label>Cost ($)</label>
                input type="number" step="0.01" name="amount" placeholder="0.00" required>
            </div>
            <div class="field">
                <label>Priority Level</label>
                <select name="priority">
                    <% for (BudgetPriority p : BudgetPriority.values()) { %>
                        <option value=<%= p.name() %>"><%= p.getLabel() %></option>
                    <% } %>
                </select>
            </div>
            <button type="submit">Add to Budget</button>
        </form>
     </div>

     <div class="card">
         <h2>3. Prioritized Budget Breakdown</h2>
         <div class="summary-box">
             <span>Total Income: $<%= String.format("%.2f", manager.getTotalIncome()) %></span>
             <span>Total Planned: $<%= String.format("%.2f", manager.getTotalAllocated()) %></span>
             <span>Remaining: $<%= String.format("%.2f", manager.getRemainingBalance())%></span>
         </dive>

         <table>
             <thead>
                 <tr>
                     <th>Rank</th>
                     <th>Item</th>
                     <th>Priority Tier</th>
                     <th>Amount</th>
                     <th>Funding Status</th>
                     <th>Action</th>
                 </tr>
             </thead>
             <tbody>
                 <% for (int i = 0; < expenses.size(); i++) {
                 PriorityExpense item = expenses.get(i);
                 boolean isFunded = fundedStatus.get(i);
             %>
             <tr>
                 <td>#<%= i + 1 %></td>
                 <td><%= item.getName() %></td>
                 <td><%= item.getPriority().getLabel() %></td>
                 <td>$<%= String.format("%.2f", item.getAmount()) %></td>
                 <td class="<%= isFunded ? "funded" : "unfunded" %>">
                     <%= isFunded ? "Covered by Income" : "Exceeds Budget" %>
                 </td>
                 <td>
                     <form action"budget" method"post" style="margin:0;">
                         <input type="hidden" name="action" value="deleteExpense">
                         <input type"hidden" name="index" value="<%= i %>">
                         <button type="submit" class=btn-danger">Remove</button>
                     </form>
                 </td>
             </tr>
             <% } %>
         </tbody>
      </table>
    </div>

    </body>
    </html>

