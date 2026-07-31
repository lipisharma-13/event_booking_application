package com.example.event_booking.controller;


import com.example.event_booking.dto.venue.VenueCreateRequest;
import com.example.event_booking.dto.venue.VenueResponse;
import com.example.event_booking.services.VenueService;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/venues")
public class VenueController {


    private final VenueService venueService;


    public VenueController(VenueService venueService) {
        this.venueService = venueService;
    }



    @PostMapping
    public VenueResponse createVenue(
            @RequestBody VenueCreateRequest request
    ){

        return venueService.createVenue(request);
    }



    @GetMapping
    public List<VenueResponse> getAllVenues(){

        return venueService.getAllVenues();
    }



    @GetMapping("/{id}")
    public VenueResponse getVenueById(
            @PathVariable Long id
    ){

        return venueService.getVenueById(id);
    }



    @PutMapping("/{id}")
    public VenueResponse updateVenue(
            @PathVariable Long id,
            @RequestBody VenueCreateRequest request
    ){

        return venueService.updateVenue(id, request);
    }



    @DeleteMapping("/{id}")
    public String deleteVenue(
            @PathVariable Long id
    ){

        return venueService.deleteVenue(id);
    }
}