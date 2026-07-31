package com.example.event_booking.security;


import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import org.springframework.web.filter.OncePerRequestFilter;


import java.io.IOException;


@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {


    private final JwtUtil jwtUtil;

    private final UserContext userContext;


    public JwtAuthenticationFilter(
            JwtUtil jwtUtil,
            UserContext userContext
    ) {
        this.jwtUtil = jwtUtil;
        this.userContext = userContext;
    }


    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {


        String authHeader = request.getHeader("Authorization");


        if(authHeader != null && authHeader.startsWith("Bearer ")) {


            String token = authHeader.substring(7);


            if(jwtUtil.validateToken(token)) {


                int userId = jwtUtil.extractUserId(token);


                userContext.setCurrentUser(userId);



                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                userId,
                                null,
                                null
                        );


                SecurityContextHolder
                        .getContext()
                        .setAuthentication(authentication);

            }

        }


        try {

            filterChain.doFilter(request,response);

        }
        finally {

            userContext.clear();

        }
    }
}