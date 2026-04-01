package com.campus.campus.finance.service;

import com.campus.campus.finance.entity.ClubWallet;
import com.campus.campus.finance.reposiratories.ClubWalletRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class ClubWalletService {

    private final ClubWalletRepository clubWalletRepository;

    public ClubWalletService(ClubWalletRepository clubWalletRepository) {
        this.clubWalletRepository = clubWalletRepository;
    }

    public ClubWallet getWalletByClubId(Long clubId) {
        return clubWalletRepository.findByClubId(clubId)
                .orElseThrow(() -> new RuntimeException("Club wallet not found"));
    }

    @Transactional
    public ClubWallet addMoneyToClub(Long clubId, BigDecimal amount) {

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Amount must be positive");
        }

        ClubWallet wallet = getWalletByClubId(clubId);

        wallet.setBalance(wallet.getBalance().add(amount));

        return clubWalletRepository.save(wallet);
    }

}