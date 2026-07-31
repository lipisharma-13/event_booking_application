package com.example.event_booking.entities;

import jakarta.persistence.*;

	@Entity
	@Table(name = "venues")
	public class Venue {


	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long venueId;


	    @Column(nullable = false)
	    private String name;


	    @Column(nullable = false)
	    private String location;


	    @Column(nullable = false)
	    private Integer capacity;



	    public Venue() {
	    }


	    public Venue(
	            String name,
	            String location,
	            Integer capacity
	    ) {
	        this.name = name;
	        this.location = location;
	        this.capacity = capacity;
	    }



	    public Long getVenueId() {
	        return venueId;
	    }


	    public void setVenueId(Long venueId) {
	        this.venueId = venueId;
	    }


	    public String getName() {
	        return name;
	    }


	    public void setName(String name) {
	        this.name = name;
	    }


	    public String getLocation() {
	        return location;
	    }


	    public void setLocation(String location) {
	        this.location = location;
	    }


	    public Integer getCapacity() {
	        return capacity;
	    }


	    public void setCapacity(Integer capacity) {
	        this.capacity = capacity;
	    }
	}