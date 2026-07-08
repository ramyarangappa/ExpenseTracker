package com.sce.Project.service;



import com.sce.Project.entity.Expense;
import com.sce.Project.entity.User;
import java.util.List;

public interface ExpenseService {

    // Get all expenses for a given user
    List<Expense> getAllExpenses(User user);

    // Get expense by ID, scoped to the owning user
    Expense getExpenseByIdAndUser(Long id, User user);

    // Save a new expense
    void saveExpense(Expense expense);

    // Delete an expense, scoped to the owning user
    void deleteExpense(Long id, User user);

    // Calculate total expenses for a given user
    double getTotalExpense(User user);
}
