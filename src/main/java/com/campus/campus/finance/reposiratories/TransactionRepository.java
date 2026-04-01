package com.campus.campus.finance.reposiratories;

import com.campus.campus.finance.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByUserId(Long userId);
    boolean existsByUserIdAndEventId(Long userId, Long eventId);
}


// package com.campus.campus.finance.reposiratories;

// import com.campus.campus.finance.entity.Transaction;
// import org.springframework.data.jpa.repository.JpaRepository;

// public interface TransactionRepository extends JpaRepository<Transaction, Long> {
// }
 
