package com.example.event_booking.controller;

import com.example.event_booking.dto.event.EventCreateRequest;
import com.example.event_booking.dto.event.EventResponse;
import com.example.event_booking.dto.event.EventUpdateRequest;
import com.example.event_booking.services.EventService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    public EventResponse createEvent(
            @Valid @RequestBody EventCreateRequest request) {

        return eventService.createEvent(request);
    }
    @GetMapping("/{id}")
    public EventResponse getEventById(
            @PathVariable Long id){

        return eventService.getEventById(id);

    }
    @PutMapping("/{id}")
    public EventResponse updateEvent(
            @PathVariable Long id,
            @RequestBody EventUpdateRequest request){

        return eventService.updateEvent(id,request);

    }
    @GetMapping
    public List<EventResponse> getAllEvents() {
        return eventService.getAllEvents();
    }
    @PatchMapping("/{eventId}/cancel")
    public String cancelEvent(
            @PathVariable Long eventId) {

        eventService.cancelEvent(eventId);

        return "Event cancelled successfully.";
    }
}