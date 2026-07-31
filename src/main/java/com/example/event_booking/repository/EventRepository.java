package com.example.event_booking.repository;

import com.example.event_booking.entities.Events;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface EventRepository extends JpaRepository<Events, Long> {

    Optional<Events> findByVenue_VenueIdAndEventDate(Long venueId,
            LocalDate eventDate);
    boolean existsByVenueVenueId(Long venueId);
}