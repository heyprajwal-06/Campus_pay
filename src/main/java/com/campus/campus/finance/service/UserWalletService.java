package com.campus.campus.finance.service;

import com.campus.campus.finance.entity.UserWallet;
import com.campus.campus.finance.entity.Transaction;
import com.campus.campus.finance.reposiratories.UserWalletRepository;
import com.campus.campus.finance.reposiratories.TransactionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class UserWalletService {

    private final UserWalletRepository userWalletRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    public UserWalletService(UserWalletRepository userWalletRepository) {
        this.userWalletRepository = userWalletRepository;
    }

    public UserWallet getWalletByUserId(Long userId) {
        return userWalletRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Wallet not found"));
    }

    @Transactional
    public UserWallet addMoney(Long userId, BigDecimal amount) {

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Amount must be positive");
        }

        UserWallet wallet = getWalletByUserId(userId);

        wallet.setBalance(wallet.getBalance().add(amount));
        UserWallet savedWallet = userWalletRepository.save(wallet);

        // Create transaction record
        Transaction txn = new Transaction();
        txn.setUser(wallet.getUser());
        txn.setAmount(amount);
        txn.setType("CREDIT");

        transactionRepository.save(txn);

        return savedWallet;
    }

    @Transactional
    public void deductMoney(Long userId, BigDecimal amount) {

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Amount must be positive");
        }

        UserWallet wallet = getWalletByUserId(userId);

        if (wallet.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient balance");
        }

        wallet.setBalance(wallet.getBalance().subtract(amount));
        userWalletRepository.save(wallet);

        // Create transaction record
        Transaction txn = new Transaction();
        txn.setUser(wallet.getUser());
        txn.setAmount(amount);
        txn.setType("DEBIT");

        transactionRepository.save(txn);
    }

    public List<UserWallet> getAllWallets() {
        return userWalletRepository.findAll();
    }

        @Transactional
    public void transferMoney(Long senderId, Long receiverId, BigDecimal amount) {

    if (amount.compareTo(BigDecimal.ZERO) <= 0) {
        throw new RuntimeException("Amount must be positive");
    }

    UserWallet senderWallet = getWalletByUserId(senderId);
    UserWallet receiverWallet = getWalletByUserId(receiverId);

    if (senderWallet.getBalance().compareTo(amount) < 0) {
        throw new RuntimeException("Insufficient balance");
    }

    // deduct sender
    senderWallet.setBalance(senderWallet.getBalance().subtract(amount));

    // add receiver
    receiverWallet.setBalance(receiverWallet.getBalance().add(amount));

    userWalletRepository.save(senderWallet);
    userWalletRepository.save(receiverWallet);

    // sender transaction
    Transaction debitTxn = new Transaction();
    debitTxn.setUser(senderWallet.getUser());
    debitTxn.setAmount(amount);
    debitTxn.setType("TRANSFER_DEBIT");

    transactionRepository.save(debitTxn);

    // receiver transaction
    Transaction creditTxn = new Transaction();
    creditTxn.setUser(receiverWallet.getUser());
    creditTxn.setAmount(amount);
    creditTxn.setType("TRANSFER_CREDIT");

    transactionRepository.save(creditTxn);
    }


    //Transaction history
    public java.util.List<Transaction> getUserTransactions(Long userId) {
    return transactionRepository.findByUserId(userId);
    }
}

