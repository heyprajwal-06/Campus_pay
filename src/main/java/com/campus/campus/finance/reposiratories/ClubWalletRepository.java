package com.campus.campus.finance.reposiratories;

import com.campus.campus.finance.entity.ClubWallet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClubWalletRepository extends JpaRepository<ClubWallet, Long> {

    Optional<ClubWallet> findByClubId(Long clubId);

}

// package com.campus.campus.finance.reposiratories;

// import com.campus.campus.finance.entity.ClubWallet;
// import org.springframework.data.jpa.repository.JpaRepository;

// public interface ClubWalletRepository extends JpaRepository<ClubWallet, Long> {
// }
