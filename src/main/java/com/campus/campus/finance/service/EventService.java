package com.campus.campus.finance.service;

import com.campus.campus.finance.entity.Club;
import com.campus.campus.finance.entity.Event;
import com.campus.campus.finance.reposiratories.ClubRepository;
import com.campus.campus.finance.reposiratories.EventRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private ClubRepository clubRepository;

    public Event createEvent(Long clubId, Event event) {

        Club club = clubRepository.findById(clubId)
                .orElseThrow(() -> new RuntimeException("Club not found"));

        event.setClub(club);

        return eventRepository.save(event);
    }

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

}