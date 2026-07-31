package com.example.event_booking.services;


import com.example.event_booking.dto.venue.VenueCreateRequest;
import com.example.event_booking.dto.venue.VenueResponse;
import com.example.event_booking.entities.User;
import com.example.event_booking.entities.Venue;
import com.example.event_booking.exceptions.BadRequestException;
import com.example.event_booking.exceptions.UnauthorizedException;
import com.example.event_booking.repository.UserRepository;
import com.example.event_booking.repository.VenueRepository;
import com.example.event_booking.repository.EventRepository;
import com.example.event_booking.security.UserContext;

import java.util.List;

import org.springframework.stereotype.Service;



@Service
public class VenueService {


    private final VenueRepository venueRepository;
    private final UserRepository userRepository;
    private final UserContext userContext;
    private final EventRepository eventRepository;


    public VenueService(
            VenueRepository venueRepository,
            UserRepository userRepository,
            UserContext userContext,
            EventRepository eventRepository
    ){

        this.venueRepository = venueRepository;
        this.userRepository = userRepository;
        this.userContext = userContext;
        this.eventRepository = eventRepository;

    }


    public VenueResponse createVenue(VenueCreateRequest request) {


        Integer userId = userContext.getCurrentUserId();


        User admin = userRepository.findById(userId)
                .orElseThrow(() -> 
                new BadRequestException("User not found"));



        if(!"ADMIN".equalsIgnoreCase(admin.getRole())) {

            throw new UnauthorizedException(
                    "Only admin can create venues"
            );
        }



        if(request.getCapacity() == null 
                || request.getCapacity() <= 0) {

            throw new BadRequestException(
                    "Capacity must be greater than zero"
            );
        }



        Venue venue = new Venue(
                request.getName(),
                request.getLocation(),
                request.getCapacity()
        );


        Venue saved = venueRepository.save(venue);



        return new VenueResponse(
                saved.getVenueId(),
                saved.getName(),
                saved.getLocation(),
                saved.getCapacity()
        );
    }
    public List<VenueResponse> getAllVenues() {

        return venueRepository.findAll()
                .stream()
                .map(venue -> new VenueResponse(
                        venue.getVenueId(),
                        venue.getName(),
                        venue.getLocation(),
                        venue.getCapacity()
                ))
                .toList();
    }
    public VenueResponse getVenueById(Long id) {


        Venue venue = venueRepository.findById(id)
                .orElseThrow(() ->
                        new BadRequestException("Venue not found")
                );


        return new VenueResponse(
                venue.getVenueId(),
                venue.getName(),
                venue.getLocation(),
                venue.getCapacity()
        );
    }
    public VenueResponse updateVenue(
            Long id,
            VenueCreateRequest request
    ) {


        Integer userId = userContext.getCurrentUserId();


        User admin = userRepository.findById(userId)
                .orElseThrow(() ->
                        new BadRequestException("User not found")
                );


        if(!"ADMIN".equalsIgnoreCase(admin.getRole())) {

            throw new UnauthorizedException(
                    "Only admin can update venues"
            );
        }



        Venue venue = venueRepository.findById(id)
                .orElseThrow(() ->
                        new BadRequestException("Venue not found")
                );


        if(request.getCapacity() == null 
                || request.getCapacity() <= 0){

            throw new BadRequestException(
                    "Capacity must be greater than zero"
            );
        }


        venue.setName(request.getName());
        venue.setLocation(request.getLocation());
        venue.setCapacity(request.getCapacity());


        Venue updated = venueRepository.save(venue);



        return new VenueResponse(
                updated.getVenueId(),
                updated.getName(),
                updated.getLocation(),
                updated.getCapacity()
        );
    }
    public String deleteVenue(Long id) {


        Integer userId = userContext.getCurrentUserId();


        User admin = userRepository.findById(userId)
                .orElseThrow(() ->
                        new BadRequestException("User not found")
                );


        if(!"ADMIN".equalsIgnoreCase(admin.getRole())) {

            throw new UnauthorizedException(
                    "Only admin can delete venues"
            );
        }



        Venue venue = venueRepository.findById(id)
                .orElseThrow(
                        () -> new BadRequestException("Venue not found")
                );


        if(eventRepository.existsByVenueVenueId(id)){

            throw new BadRequestException(
                    "Cannot delete venue because events are scheduled on it"
            );

        }


        venueRepository.delete(venue);


        return "Venue deleted successfully";
    }
}