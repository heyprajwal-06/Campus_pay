package com.campus.campus.finance.controller;

import com.campus.campus.finance.entity.Expense;
import com.campus.campus.finance.service.ClubExpenseService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/club")
public class ClubExpenseController {

    private final ClubExpenseService clubExpenseService;

    public ClubExpenseController(ClubExpenseService clubExpenseService) {
        this.clubExpenseService = clubExpenseService;
    }

    @PostMapping("/expense")
    @PreAuthorize("hasAnyRole('TREASURER', 'ADMIN')")
    public Expense submitExpense(
            @RequestParam Long clubId,
            @RequestParam BigDecimal amount,
            @RequestParam String description
    ) {
        return clubExpenseService.submitExpense(clubId, amount, description);
    }
}