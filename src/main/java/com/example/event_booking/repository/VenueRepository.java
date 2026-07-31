package com.example.event_booking.repository;


import com.example.event_booking.entities.Venue;
import org.springframework.data.jpa.repository.JpaRepository;


public interface VenueRepository extends JpaRepository<Venue, Long> {

}