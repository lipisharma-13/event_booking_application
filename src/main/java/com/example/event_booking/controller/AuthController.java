package com.example.event_booking.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.event_booking.dto.authentication.LoginRequest;
import com.example.event_booking.dto.authentication.LoginResponse;
import com.example.event_booking.dto.authentication.SignupRequest;
import com.example.event_booking.services.AuthService;



	@RestController
	@RequestMapping("/auth")
	public class AuthController {
	    private final AuthService authService;

	    public AuthController(AuthService authService) {
	        this.authService = authService;
	    }

	    @PostMapping("/signup")
	    public ResponseEntity<String> signup(@RequestBody SignupRequest request) {
	        
	        return ResponseEntity.ok(authService.signup(request));
	    }

	    @PostMapping("/login")
	    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
	        return ResponseEntity.ok(authService.login(request));
	    }
}
