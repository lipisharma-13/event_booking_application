package com.example.event_booking.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.event_booking.dto.booking.BookingCreateRequest;
import com.example.event_booking.dto.booking.BookingRequest;
import com.example.event_booking.dto.booking.BookingResponse;
import com.example.event_booking.services.BookingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }
    @GetMapping
    public List<BookingResponse> getAllBookings() {
        return bookingService.getAllBookings();
    }
    // Book an event
    @PostMapping
    public BookingResponse bookEvent(
            @Valid @RequestBody BookingCreateRequest request) {

        return bookingService.bookEvent(request);
    }

    // View my bookings
    @GetMapping("/my")
    public List<BookingResponse> getMyBookings() {
        return bookingService.getMyBookings();
    }

    // Cancel booking
    @DeleteMapping("/{bookingId}")
    public String cancelBooking(
            @PathVariable Long bookingId) {

        bookingService.cancelBooking(bookingId);

        return "Booking cancelled successfully.";
    }
}