package com.sce.Project.controller;


import com.sce.Project.entity.Expense;
import com.sce.Project.entity.User;
import com.sce.Project.repository.UserRepository;
import com.sce.Project.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @Autowired
    private UserRepository userRepository;

    // Resolve the currently logged-in user
    private User getCurrentUser(Authentication authentication) {
        return userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Logged-in user not found"));
    }

    // Dashboard - Display expenses for the logged-in user
    @GetMapping("/")
    public String home(Model model, Authentication authentication) {
        User user = getCurrentUser(authentication);
        model.addAttribute("expenses", expenseService.getAllExpenses(user));
        model.addAttribute("totalExpense", expenseService.getTotalExpense(user));
        return "index";
    }

    // Open Add Expense Page
    @GetMapping("/add")
    public String addExpensePage(Model model) {
        model.addAttribute("expense", new Expense());
        return "add-expense";
    }

    // Save Expense
    @PostMapping("/save")
    public String saveExpense(@ModelAttribute Expense expense, Authentication authentication) {
        expense.setUser(getCurrentUser(authentication));
        expenseService.saveExpense(expense);
        return "redirect:/";
    }

    // Open Edit Expense Page
    @GetMapping("/edit/{id}")
    public String editExpense(@PathVariable Long id, Model model, Authentication authentication) {
        User user = getCurrentUser(authentication);
        Expense expense = expenseService.getExpenseByIdAndUser(id, user);

        if (expense == null) {
            return "redirect:/";
        }

        model.addAttribute("expense", expense);
        return "edit-expense";
    }

    // Update Expense
    @PostMapping("/update")
    public String updateExpense(@ModelAttribute Expense expense, Authentication authentication) {
        User user = getCurrentUser(authentication);
        Expense existing = expenseService.getExpenseByIdAndUser(expense.getId(), user);

        if (existing == null) {
            return "redirect:/";
        }

        expense.setUser(user);
        expenseService.saveExpense(expense);
        return "redirect:/";
    }

    // Delete Expense
    @GetMapping("/delete/{id}")
    public String deleteExpense(@PathVariable Long id, Authentication authentication) {
        User user = getCurrentUser(authentication);
        expenseService.deleteExpense(id, user);
        return "redirect:/";
    }
}
