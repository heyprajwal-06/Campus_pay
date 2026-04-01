package com.campus.campus.finance.controller;

import com.campus.campus.finance.entity.Expense;
import com.campus.campus.finance.service.ExpenseService;

import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping("/create")
    public Expense createExpense(
            @RequestParam Long clubId,
            @RequestParam BigDecimal amount,
            @RequestParam String description) {

        return expenseService.createExpense(clubId, amount, description);
    }
}