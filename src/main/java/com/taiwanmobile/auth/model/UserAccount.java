package com.taiwanmobile.auth.model;

public class UserAccount {

    private final String email;
    private final String passwordHash;

    public UserAccount(String email, String passwordHash) {
        this.email = email;
        this.passwordHash = passwordHash;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }
}
