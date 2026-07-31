package com.example.event_booking.dto.event;

import java.time.LocalDateTime;

public class EventFilterRequest {
	 private LocalDateTime date;

	    private Double minPrice;

	    private Double maxPrice;

	    public EventFilterRequest() {
	    }

		public LocalDateTime getDate() {
			return date;
		}

		public void setDate(LocalDateTime date) {
			this.date = date;
		}

		public Double getMinPrice() {
			return minPrice;
		}

		public void setMinPrice(Double minPrice) {
			this.minPrice = minPrice;
		}

		public Double getMaxPrice() {
			return maxPrice;
		}

		public void setMaxPrice(Double maxPrice) {
			this.maxPrice = maxPrice;
		}

}
