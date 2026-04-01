package com.campus.campus.finance.controller;

import com.campus.campus.finance.entity.Club;
import com.campus.campus.finance.service.ClubService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clubs")
public class ClubController {

    private final ClubService clubService;

    public ClubController(ClubService clubService) {
        this.clubService = clubService;
    }

    @PostMapping("/register")
    public Club registerClub(@RequestBody Club club) {
        return clubService.registerClub(club);
    }
}