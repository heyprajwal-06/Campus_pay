package com.campus.campus.finance.controller;

import com.campus.campus.finance.service.TicketService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping("/buy")
    @PreAuthorize("hasAnyRole('STUDENT', 'ADMIN')")
    public String buyTicket(
            @RequestParam Long userId,
            @RequestParam Long eventId) {
        return ticketService.buyTicket(userId, eventId);
    }
}