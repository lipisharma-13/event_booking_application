package com.example.event_booking.dto.venue;


public class VenueResponse {


    private Long venueId;

    private String name;

    private String location;

    private Integer capacity;



    public VenueResponse(
            Long venueId,
            String name,
            String location,
            Integer capacity
    ) {
        this.venueId = venueId;
        this.name = name;
        this.location = location;
        this.capacity = capacity;
    }



    public Long getVenueId() {
        return venueId;
    }


    public String getName() {
        return name;
    }


    public String getLocation() {
        return location;
    }


    public Integer getCapacity() {
        return capacity;
    }
}