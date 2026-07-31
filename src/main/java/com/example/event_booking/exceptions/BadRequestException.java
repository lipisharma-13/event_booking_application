package com.example.event_booking.exceptions;
import java.lang.RuntimeException;

public class BadRequestException extends RuntimeException{
	public BadRequestException(String message) {
		super(message);
	}
}
