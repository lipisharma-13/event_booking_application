package com.example.event_booking.services;

import com.example.event_booking.dto.event.EventCreateRequest;
import com.example.event_booking.dto.event.EventResponse;
import com.example.event_booking.dto.event.EventUpdateRequest;
import com.example.event_booking.entities.Events;
import com.example.event_booking.entities.User;
import com.example.event_booking.entities.Venue;
import com.example.event_booking.enums.EventStatus;
import com.example.event_booking.exceptions.BadRequestException;
import com.example.event_booking.exceptions.UnauthorizedException;
import com.example.event_booking.repository.EventRepository;
import com.example.event_booking.repository.UserRepository;
import com.example.event_booking.repository.VenueRepository;
import com.example.event_booking.security.UserContext;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EventService {

    private final EventRepository eventRepository;
    private final VenueRepository venueRepository;
    private final UserRepository userRepository;
    private final UserContext userContext;

    public EventService(EventRepository eventRepository,
                        VenueRepository venueRepository,
                        UserRepository userRepository,
                        UserContext userContext) {

        this.eventRepository = eventRepository;
        this.venueRepository = venueRepository;
        this.userRepository = userRepository;
        this.userContext = userContext;
    }
    private EventResponse mapToResponse(Events event) {

        EventResponse response = new EventResponse();

        response.setEventId(event.getEventId());
        response.setTitle(event.getTitle());
        response.setDescription(event.getDescription());
        response.setEventDate(event.getEventDate());
        response.setAvailableSeats(event.getAvailableSeats());
        response.setStatus(event.getStatus().name());
        response.setOrganiserName(
                event.getOrganiser().getName());

        response.setVenueName(
                event.getVenue().getName());

        response.setVenueLocation(
                event.getVenue().getLocation());

        return response;
    }
    public EventResponse createEvent(EventCreateRequest request) {

        Integer userId = userContext.getCurrentUserId();

        User organiser = userRepository.findById(userId)
                .orElseThrow(() -> new BadRequestException("User not found"));
        System.out.println("Logged in user: " + organiser.getEmail());
        System.out.println("Role: " + organiser.getRole());
        if (!"ORGANISER".equalsIgnoreCase(organiser.getRole())) {
            throw new UnauthorizedException("Only organisers can create events.");
        }

        Venue venue = venueRepository.findById(request.getVenueId())
                .orElseThrow(() -> new BadRequestException("Venue not found"));

        eventRepository.findByVenue_VenueIdAndEventDate(
                venue.getVenueId(),
                request.getEventDate())
                .ifPresent(event -> {
                    throw new BadRequestException("Venue is already booked on this date.");
                });

        if (request.getAvailableSeats() == null) {
            throw new BadRequestException("Available seats are required");
        }

        if (request.getAvailableSeats() > venue.getCapacity()) {
            throw new BadRequestException(
                    "Available seats cannot exceed venue capacity.");
        }
        Events event = new Events();

        event.setTitle(request.getTitle());
        event.setDescription(request.getDescription());
        event.setEventDate(request.getEventDate());
        event.setAvailableSeats(request.getAvailableSeats());
        event.setVenue(venue);
        event.setOrganiser(organiser);
        event.setStatus(EventStatus.UPCOMING);
        Events savedEvent = eventRepository.save(event);

        return mapToResponse(savedEvent);
    }
    public EventResponse getEventById(Long eventId){

        Events event = eventRepository.findById(eventId)
                .orElseThrow(
                        () -> new BadRequestException("Event not found")
                );


        return mapToResponse(event);

    }
    public List<EventResponse> getAllEvents() {

        List<Events> events = eventRepository.findAll();

        return events.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    public EventResponse updateEvent(
            Long eventId,
            EventUpdateRequest request){


        Integer userId = userContext.getCurrentUserId();


        Events event = eventRepository.findById(eventId)
                .orElseThrow(
                        () -> new BadRequestException("Event not found")
                );


        if(event.getOrganiser().getUserId()!=userId){

            throw new UnauthorizedException(
                    "You can update only your own events"
            );

        }


        if(request.getTitle()!=null){
            event.setTitle(request.getTitle());
        }


        if(request.getDescription()!=null){
            event.setDescription(request.getDescription());
        }


        if(request.getEventDate()!=null){

            boolean exists =
            eventRepository
            .findByVenue_VenueIdAndEventDate(
                    event.getVenue().getVenueId(),
                    request.getEventDate()
            ).isPresent();


            if(exists &&
               !event.getEventDate()
               .equals(request.getEventDate())){

                throw new BadRequestException(
                        "Venue already booked on this date"
                );
            }


            event.setEventDate(request.getEventDate());

        }


        if(request.getAvailableSeats()!=null){

            if(request.getAvailableSeats()
                    > event.getVenue().getCapacity()){

                throw new BadRequestException(
                        "Seats exceed venue capacity"
                );

            }


            event.setAvailableSeats(
                    request.getAvailableSeats()
            );

        }


        Events updated =
                eventRepository.save(event);


        return mapToResponse(updated);

    }
    public void cancelEvent(Long eventId) {

        Integer userId = userContext.getCurrentUserId();

        Events event = eventRepository.findById(eventId)
                .orElseThrow(() ->
                        new BadRequestException("Event not found"));

        if (event.getOrganiser().getUserId()!=userId) {
            throw new UnauthorizedException(
                    "You can cancel only your own events.");
        }

        event.setStatus(EventStatus.CANCELLED);

        eventRepository.save(event);
    }

}