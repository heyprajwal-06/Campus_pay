package com.campus.campus.finance.controller;

import com.campus.campus.finance.entity.ClubWallet;
import com.campus.campus.finance.service.ClubWalletService;

import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/clubwallet")
public class ClubWalletController {

    private final ClubWalletService clubWalletService;

    public ClubWalletController(ClubWalletService clubWalletService) {
        this.clubWalletService = clubWalletService;
    }

    // Add money to club wallet
    @PostMapping("/add")
    public ClubWallet addMoney(
            @RequestParam Long clubId,
            @RequestParam BigDecimal amount) {

        return clubWalletService.addMoneyToClub(clubId, amount);
    }

    // Get club wallet
    @GetMapping("/{clubId}")
    public ClubWallet getClubWallet(@PathVariable Long clubId) {
        return clubWalletService.getWalletByClubId(clubId);
    }
}