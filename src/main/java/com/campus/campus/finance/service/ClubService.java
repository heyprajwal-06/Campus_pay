package com.campus.campus.finance.service;

import com.campus.campus.finance.entity.Club;
import com.campus.campus.finance.entity.ClubWallet;
import com.campus.campus.finance.reposiratories.ClubRepository;
import com.campus.campus.finance.reposiratories.ClubWalletRepository;

import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
public class ClubService {

    private final ClubRepository clubRepository;
    private final ClubWalletRepository clubWalletRepository;

    public ClubService(ClubRepository clubRepository,
                       ClubWalletRepository clubWalletRepository) {
        this.clubRepository = clubRepository;
        this.clubWalletRepository = clubWalletRepository;
    }

    public Club registerClub(Club club) {

        Club savedClub = clubRepository.save(club);

        ClubWallet wallet = new ClubWallet();
        wallet.setClub(savedClub);
        wallet.setBalance(BigDecimal.ZERO);

        clubWalletRepository.save(wallet);

        return savedClub;
    }
}