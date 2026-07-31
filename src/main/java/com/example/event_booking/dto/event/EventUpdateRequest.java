package com.example.event_booking.dto.event;


import java.time.LocalDate;


public class EventUpdateRequest {


    private String title;

    private String description;

    private LocalDate eventDate;

    private Integer availableSeats;


    public EventUpdateRequest(){}


    public String getTitle(){
        return title;
    }


    public void setTitle(String title){
        this.title=title;
    }


    public String getDescription(){
        return description;
    }


    public void setDescription(String description){
        this.description=description;
    }


    public LocalDate getEventDate(){
        return eventDate;
    }


    public void setEventDate(LocalDate eventDate){
        this.eventDate=eventDate;
    }


    public Integer getAvailableSeats(){
        return availableSeats;
    }


    public void setAvailableSeats(Integer availableSeats){
        this.availableSeats=availableSeats;
    }

}