package com.campus.campus.finance.dto;

import com.campus.campus.finance.entity.User;

public class AuthRequest {

    private String username;
    private String password;
    private User.Role role; // used only during registration

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public User.Role getRole() { return role; }
    public void setRole(User.Role role) { this.role = role; }
}
