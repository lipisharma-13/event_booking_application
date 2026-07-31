package com.example.event_booking.security;

import org.springframework.stereotype.Component;

@Component
public class UserContext {

    private static final ThreadLocal<Integer> currentUser = new ThreadLocal<>();


    public void setCurrentUser(Integer userId) {
        currentUser.set(userId);
    }


    public Integer getCurrentUserId() {
        return currentUser.get();
    }


    public void clear() {
        currentUser.remove();
    }
}