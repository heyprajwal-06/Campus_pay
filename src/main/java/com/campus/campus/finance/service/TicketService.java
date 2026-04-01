package com.campus.campus.finance.service;

import com.campus.campus.finance.entity.*;
import com.campus.campus.finance.reposiratories.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class TicketService {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private UserWalletRepository userWalletRepository;

    @Autowired
    private ClubWalletRepository clubWalletRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Transactional
public String buyTicket(Long userId, Long eventId) {

    if (transactionRepository.existsByUserIdAndEventId(userId, eventId)) {
    throw new RuntimeException("User already purchased ticket for this event");
    }

    Event event = eventRepository.findById(eventId)
            .orElseThrow(() -> new RuntimeException("Event not found"));

    if (event.getTicketsAvailable() == null || event.getTicketsAvailable() <= 0) {
        throw new RuntimeException("Tickets sold out");
    }

    UserWallet userWallet = userWalletRepository.findByUserId(userId)
            .orElseThrow(() -> new RuntimeException("User wallet not found"));

    ClubWallet clubWallet = clubWalletRepository.findByClubId(event.getClub().getId())
            .orElseThrow(() -> new RuntimeException("Club wallet not found"));

    BigDecimal price = event.getTicketPrice();

    if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) {
        throw new RuntimeException("Invalid ticket price");
    }

    if (userWallet.getBalance().compareTo(price) < 0) {
        throw new RuntimeException("Insufficient balance");
    }

    // 💸 Deduct from user
    userWallet.setBalance(userWallet.getBalance().subtract(price));
    userWalletRepository.save(userWallet);

    // 💰 Add to club
    clubWallet.setBalance(clubWallet.getBalance().add(price));
    clubWalletRepository.save(clubWallet);

    // 🎟 Reduce tickets
    event.setTicketsAvailable(event.getTicketsAvailable() - 1);
    eventRepository.save(event);

    // 🧾 Save transaction
    Transaction txn = new Transaction();
    txn.setUser(userWallet.getUser());
    txn.setAmount(price);
    txn.setType("TICKET_PURCHASE");
    txn.setEvent(event); 

    transactionRepository.save(txn);

    return "Ticket purchased successfully";
}
}
//     @Transactional
//     public String buyTicket(Long userId, Long eventId) {

//         Event event = eventRepository.findById(eventId)
//                 .orElseThrow(() -> new RuntimeException("Event not found"));

//         if (event.getTicketsAvailable() == null || event.getTicketsAvailable() <= 0) {
//     throw new RuntimeException("Tickets sold out");
//         }

//         UserWallet userWallet = userWalletRepository.findByUserId(userId)
//                 .orElseThrow(() -> new RuntimeException("User wallet not found"));

//         ClubWallet clubWallet = clubWalletRepository.findByClubId(event.getClub().getId())
//                 .orElseThrow(() -> new RuntimeException("Club wallet not found"));

//         BigDecimal price = event.getTicketPrice();

//         if(userWallet.getBalance().compareTo(price) < 0){
//             throw new RuntimeException("Insufficient balance");
//         }

//         // deduct from user
//         userWallet.setBalance(userWallet.getBalance().subtract(price));
//         userWalletRepository.save(userWallet);

//         // add to club
//         clubWallet.setBalance(clubWallet.getBalance().add(price));
//         clubWalletRepository.save(clubWallet);

//         // reduce ticket count
//         event.setTicketsAvailable(event.getTicketsAvailable() - 1);
//         eventRepository.save(event);

//         // transaction record
//         Transaction txn = new Transaction();
//         txn.setUser(userWallet.getUser());
//         txn.setAmount(price);
//         txn.setType("TICKET_PURCHASE");

//         transactionRepository.save(txn);

//         return "Ticket purchased successfully";
//     }
// }