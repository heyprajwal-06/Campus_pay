package com.campus.campus.finance.service;

import com.campus.campus.finance.entity.ClubWallet;
import com.campus.campus.finance.entity.Expense;
import com.campus.campus.finance.reposiratories.ClubWalletRepository;
import com.campus.campus.finance.reposiratories.ExpenseRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final ClubWalletRepository clubWalletRepository;

    public ExpenseService(ExpenseRepository expenseRepository,
                          ClubWalletRepository clubWalletRepository) {
        this.expenseRepository = expenseRepository;
        this.clubWalletRepository = clubWalletRepository;
    }

    @Transactional
    public Expense createExpense(Long clubId, BigDecimal amount, String description) {

        ClubWallet wallet = clubWalletRepository.findByClubId(clubId)
                .orElseThrow(() -> new RuntimeException("Club wallet not found"));

        if (wallet.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient club balance");
        }

        wallet.setBalance(wallet.getBalance().subtract(amount));
        clubWalletRepository.save(wallet);

        Expense expense = new Expense();
        expense.setAmount(amount);
        expense.setDescription(description);
        expense.setClub(wallet.getClub());

        return expenseRepository.save(expense);
    }
}