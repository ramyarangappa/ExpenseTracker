package com.sce.Project.service.Impl;



import com.sce.Project.entity.Expense;
import com.sce.Project.entity.User;
import com.sce.Project.repository.ExpenseRepository;
import com.sce.Project.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseServiceImpl implements ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    // Get all expenses for a user
    @Override
    public List<Expense> getAllExpenses(User user) {
        return expenseRepository.findByUser(user);
    }

    // Get expense by ID, only if it belongs to the given user
    @Override
    public Expense getExpenseByIdAndUser(Long id, User user) {
        Expense expense = expenseRepository.findById(id).orElse(null);

        if (expense != null && expense.getUser() != null && expense.getUser().getId().equals(user.getId())) {
            return expense;
        }

        return null;
    }

    // Save new or existing expense
    @Override
    public void saveExpense(Expense expense) {
        expenseRepository.save(expense);
    }

    // Delete expense, only if it belongs to the given user
    @Override
    public void deleteExpense(Long id, User user) {
        Expense expense = getExpenseByIdAndUser(id, user);

        if (expense != null) {
            expenseRepository.deleteById(id);
        }
    }

    // Calculate total expense for a user
    @Override
    public double getTotalExpense(User user) {

        List<Expense> expenses = expenseRepository.findByUser(user);

        double total = 0;

        for (Expense expense : expenses) {
            total += expense.getAmount();
        }

        return total;
    }
}
