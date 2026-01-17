package org.example.model;


public class UserContext {
    private final String userId;

    public UserContext(String userId) {
        this.userId = userId;
    }

    public String getUserId() {
        return userId;
    }
}