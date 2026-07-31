package com.example.event_booking.services;
import java.util.List;
import com.example.event_booking.entities.Booking;
import java.util.stream.Collectors;
import com.example.event_booking.dto.booking.BookingCreateRequest;
import com.example.event_booking.dto.booking.BookingRequest;
import com.example.event_booking.dto.booking.BookingResponse;
import com.example.event_booking.entities.Booking;
import com.example.event_booking.entities.Events;
import com.example.event_booking.entities.User;
import com.example.event_booking.enums.BookingStatus;
import com.example.event_booking.enums.EventStatus;
import com.example.event_booking.exceptions.BadRequestException;
import com.example.event_booking.exceptions.UnauthorizedException;
import com.example.event_booking.repository.BookingRepository;
import com.example.event_booking.repository.EventRepository;
import com.example.event_booking.repository.UserRepository;
import com.example.event_booking.security.UserContext;

import jakarta.validation.Valid;

import org.springframework.stereotype.Service;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final EventRepository eventRepository;
    private final UserRepository userRepository;
    private final UserContext userContext;

    public BookingService(
            BookingRepository bookingRepository,
            EventRepository eventRepository,
            UserRepository userRepository,
            UserContext userContext) {

        this.bookingRepository = bookingRepository;
        this.eventRepository = eventRepository;
        this.userRepository = userRepository;
        this.userContext = userContext;
    }
    private BookingResponse mapToResponse(Booking booking) {

        return new BookingResponse(
                booking.getBookingId(),
                booking.getUser().getName(),          // change if your User uses another field
                booking.getEvent().getTitle(),
                booking.getEvent().getEventDate(),
                booking.getTicketsCount(),
                booking.getBookingDate(),
                booking.getStatus().name()
        );
    }
    
    public List<BookingResponse> getMyBookings() {

        Integer userId = userContext.getCurrentUserId();

        List<Booking> bookings =
                bookingRepository.findByUserUserId(userId);

        return bookings.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    public void cancelBooking(Long bookingId) {

        Integer userId = userContext.getCurrentUserId();

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() ->
                        new BadRequestException("Booking not found"));

        if (booking.getUser().getUserId()!=userId) {

            throw new UnauthorizedException(
                    "You can cancel only your own booking");
        }


        if (booking.getStatus() == BookingStatus.CANCELLED) {

            throw new BadRequestException(
                    "Booking already cancelled");
        }


        Events event = booking.getEvent();

        event.setAvailableSeats(
                event.getAvailableSeats()
                + booking.getTicketsCount()
        );

        eventRepository.save(event);


        booking.setStatus(BookingStatus.CANCELLED);

        bookingRepository.save(booking);
    }
    public List<BookingResponse> getAllBookings() {

        Integer userId = userContext.getCurrentUserId();

        User admin = userRepository.findById(userId)
                .orElseThrow(() ->
                        new BadRequestException("User not found"));

        if (!"ADMIN".equalsIgnoreCase(admin.getRole())) {
            throw new UnauthorizedException(
                    "Only admin can view all bookings.");
        }

        return bookingRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    public BookingResponse bookEvent(BookingCreateRequest request) {

        Integer userId = userContext.getCurrentUserId();

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new BadRequestException("User not found"));

        if (!"USER".equalsIgnoreCase(user.getRole())) {
            throw new UnauthorizedException(
                    "Only users can book events.");
        }

        Events event = eventRepository.findById(request.getEventId())
                .orElseThrow(() ->
                        new BadRequestException("Event not found"));
        if (event.getEventDate().isBefore(java.time.LocalDate.now())) {
            throw new BadRequestException("Cannot book a past event.");
        }
        Booking existingBooking =
                bookingRepository
                        .findByUserUserIdAndEventEventId(
                                userId,
                                request.getEventId())
                        .orElse(null);

        if (existingBooking != null &&
            existingBooking.getStatus() == BookingStatus.BOOKED) {

            throw new BadRequestException(
                    "You have already booked this event.");
        }
        if (event.getStatus() == EventStatus.CANCELLED) {
            throw new BadRequestException(
                    "This event has been cancelled.");
        }
        if (event.getStatus() == EventStatus.COMPLETED) {
            throw new BadRequestException(
                    "This event has already ended.");
        }
        if (request.getTicketsCount() > event.getAvailableSeats()) {
            throw new BadRequestException(
                    "Not enough seats available.");
        }

        event.setAvailableSeats(
                event.getAvailableSeats()
                        - request.getTicketsCount());

        eventRepository.save(event);

        Booking booking = new Booking();

        booking.setUser(user);
        booking.setEvent(event);
        booking.setTicketsCount(request.getTicketsCount());
        booking.setBookingDate(java.time.LocalDateTime.now());
        booking.setStatus(BookingStatus.BOOKED);

        Booking savedBooking = bookingRepository.save(booking);

        return mapToResponse(savedBooking);
    }
}