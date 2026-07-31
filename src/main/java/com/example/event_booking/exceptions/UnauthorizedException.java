package com.example.event_booking.exceptions;
import java.lang.RuntimeException;

public class UnauthorizedException extends RuntimeException{
	public UnauthorizedException(String message) {
		super(message);
	}
}
