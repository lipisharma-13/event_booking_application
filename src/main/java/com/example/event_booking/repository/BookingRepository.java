package com.example.event_booking.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.event_booking.entities.Booking;

	import com.example.event_booking.entities.Booking;
	import org.springframework.data.jpa.repository.JpaRepository;

	import java.util.List;
	import java.util.Optional;

	public interface BookingRepository extends JpaRepository<Booking, Long> {

	    List<Booking> findByUserUserId(Integer userId);

	    Optional<Booking> findByUserUserIdAndEventEventId(
	            Integer userId,
	            Long eventId
	    );

	    boolean existsByEventEventIdAndStatus(
	            Long eventId,
	            String status
	    );
	}