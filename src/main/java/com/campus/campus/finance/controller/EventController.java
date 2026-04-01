package com.campus.campus.finance.controller;

import com.campus.campus.finance.entity.Event;
import com.campus.campus.finance.service.EventService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/events")
public class EventController {

    @Autowired
    private EventService eventService;

    // Create Event
    @PostMapping("/club/{clubId}")
    public Event createEvent(@PathVariable Long clubId, @RequestBody Event event) {
        return eventService.createEvent(clubId, event);
    }

    // Get All Events
    @GetMapping
    public List<Event> getEvents() {
        return eventService.getAllEvents();
    }

}