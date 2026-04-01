package com.campus.campus.finance.controller;

import com.campus.campus.finance.entity.Transaction;
import com.campus.campus.finance.entity.UserWallet;
import com.campus.campus.finance.service.UserWalletService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/wallet")
public class UserWalletController {

    private final UserWalletService userWalletService;

    public UserWalletController(UserWalletService userWalletService) {
        this.userWalletService = userWalletService;
    }

    // Any authenticated user can view their own wallet
    @GetMapping("/{userId}")
    public UserWallet getWallet(@PathVariable Long userId) {
        return userWalletService.getWalletByUserId(userId);
    }

    // Only ADMIN can top-up a wallet (like a cashier desk operation)
    @PostMapping("/add-money")
    @PreAuthorize("hasRole('ADMIN')")
    public UserWallet addMoney(
            @RequestParam Long userId,
            @RequestParam BigDecimal amount) {
        return userWalletService.addMoney(userId, amount);
    }

    // Only ADMIN can deduct money manually
    @PostMapping("/deduct-money")
    @PreAuthorize("hasRole('ADMIN')")
    public UserWallet deductMoney(
            @RequestParam Long userId,
            @RequestParam BigDecimal amount) {
        userWalletService.deductMoney(userId, amount);
        return userWalletService.getWalletByUserId(userId);
    }

    // Students and Admins can transfer money between wallets
    @PostMapping("/transfer")
    @PreAuthorize("hasAnyRole('STUDENT', 'ADMIN')")
    public String transferMoney(
            @RequestParam Long senderId,
            @RequestParam Long receiverId,
            @RequestParam BigDecimal amount) {
        userWalletService.transferMoney(senderId, receiverId, amount);
        return "Transfer successful";
    }

    // ADMIN-only: view all wallets
    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserWallet> getAllWallets() {
        return userWalletService.getAllWallets();
    }

    // Any authenticated user can view their transaction history
    @GetMapping("/transactions")
    public List<Transaction> getUserTransactions(@RequestParam Long userId) {
        return userWalletService.getUserTransactions(userId);
    }
}