package com.example.event_booking.dto.booking;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.event_booking.enums.BookingStatus;

public class BookingResponse {

    private Long bookingId;

    private String userName;

    private String eventTitle;

    private LocalDate eventDate;

    private Integer ticketsCount;

    private LocalDateTime bookingDate;

    private String bookingStatus;


    public BookingResponse() {
    }


    public BookingResponse(
            Long bookingId,
            String userName,
            String eventTitle,
            LocalDate eventDate,
            Integer ticketsCount,
            LocalDateTime bookingDate,
            String bookingStatus) {

        this.bookingId = bookingId;
        this.userName = userName;
        this.eventTitle = eventTitle;
        this.eventDate = eventDate;
        this.ticketsCount = ticketsCount;
        this.bookingDate = bookingDate;
        this.bookingStatus = bookingStatus;
    }
	public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }


    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }


    public String getEventTitle() {
        return eventTitle;
    }

    public void setEventTitle(String eventTitle) {
        this.eventTitle = eventTitle;
    }


    public LocalDate getEventDate() {
        return eventDate;
    }

    public void setEventDate(LocalDate eventDate) {
        this.eventDate = eventDate;
    }


    public Integer getTicketsCount() {
        return ticketsCount;
    }

    public void setTicketsCount(Integer ticketsCount) {
        this.ticketsCount = ticketsCount;
    }


    public LocalDateTime getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDateTime bookingDate) {
        this.bookingDate = bookingDate;
    }


    public String getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }
    
}