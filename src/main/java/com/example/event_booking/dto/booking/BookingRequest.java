package com.example.event_booking.dto.booking;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class BookingRequest {
//
//    @NotNull
//    private Long eventId;
//
//    public BookingRequest() {
//    }
//
//    public Long getEventId() {
//        return eventId;
//    }
//
//    public void setEventId(Long eventId) {
//        this.eventId = eventId;
//    }
	 @NotNull(message = "Event Id is required")
	    private Long eventId;

	    @NotNull(message = "Tickets count is required")
	    @Min(value = 1, message = "At least one ticket must be booked")
	    private Integer ticketsCount;

	    public BookingRequest() {
	    }

	    public Long getEventId() {
	        return eventId;
	    }

	    public void setEventId(Long eventId) {
	        this.eventId = eventId;
	    }

	    public Integer getTicketsCount() {
	        return ticketsCount;
	    }

	    public void setTicketsCount(Integer ticketsCount) {
	        this.ticketsCount = ticketsCount;
	    }
}