package com.example.event_booking.services;

import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.event_booking.dto.authentication.LoginRequest;
import com.example.event_booking.dto.authentication.LoginResponse;
import com.example.event_booking.dto.authentication.SignupRequest;
import com.example.event_booking.entities.User;
import com.example.event_booking.exceptions.BadRequestException;
import com.example.event_booking.exceptions.UnauthorizedException;
import com.example.event_booking.repository.UserRepository;
import com.example.event_booking.security.JwtUtil;


@Service
public class AuthService {
	private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, JwtUtil jwtUtil, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }
    
  
    public String signup(SignupRequest request) {

        if (request.getName() == null || request.getName().isBlank()) {
            throw new BadRequestException("Name is required");
        }

        if (request.getEmail() == null || request.getEmail().isBlank()) {
            throw new BadRequestException("Email is required");
        }

        if (request.getPassword() == null || request.getPassword().isBlank()) {
            throw new BadRequestException("Password is required");
        }


        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new BadRequestException("Email already exists");
        }


        if (request.getRole() == null || request.getRole().isBlank()) {
            throw new BadRequestException("Role is required");
        }


        String role = request.getRole().toUpperCase();


        if (!role.equals("ADMIN")
                && !role.equals("ORGANISER")
                && !role.equals("USER")) {

            throw new BadRequestException("Invalid role");
        }


        User user = new User(
                request.getName(),
                request.getEmail(),
                passwordEncoder.encode(request.getPassword()),
                role
        );


        userRepository.save(user);


        return "User registered successfully";
    }
    
    public LoginResponse login(LoginRequest request) {
        if (request.getEmail() == null || request.getEmail().isBlank()) {
            throw new BadRequestException("Email is required");
        }	
        if (request.getPassword() == null || request.getPassword().isBlank()) {
            throw new BadRequestException("Password is required");
        }

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UnauthorizedException("Invalid email or password"));

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        )) {
            throw new UnauthorizedException("Invalid email or password");
        }

        String token = jwtUtil.generateToken(user.getUserId(), user.getEmail());
        
        return new LoginResponse(token);
    }
    
}
