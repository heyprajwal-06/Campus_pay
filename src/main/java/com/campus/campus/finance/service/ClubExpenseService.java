package com.campus.campus.finance.service;

import com.campus.campus.finance.entity.*;
import com.campus.campus.finance.reposiratories.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class ClubExpenseService {

    private final ClubWalletRepository clubWalletRepository;
    private final ExpenseRepository expenseRepository;

    public ClubExpenseService(
            ClubWalletRepository clubWalletRepository,
            ExpenseRepository expenseRepository
    ) {
        this.clubWalletRepository = clubWalletRepository;
        this.expenseRepository = expenseRepository;
    }

    @Transactional
    public Expense submitExpense(Long clubId, BigDecimal amount, String description) {

        ClubWallet wallet = clubWalletRepository.findByClubId(clubId)
                .orElseThrow(() -> new RuntimeException("Club wallet not found"));

        if(wallet.getBalance().compareTo(amount) < 0){
            throw new RuntimeException("Insufficient club balance");
        }

        wallet.setBalance(wallet.getBalance().subtract(amount));
        clubWalletRepository.save(wallet);

        Expense expense = new Expense();
        expense.setClub(wallet.getClub());
        expense.setAmount(amount);
        expense.setDescription(description);

        return expenseRepository.save(expense);
    }
}