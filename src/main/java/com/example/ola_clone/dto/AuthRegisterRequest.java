package com.example.ola_clone.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthRegisterRequest {

    @NotBlank
    @Size(min = 3, message = "Username must be at least 3 chars")
    private String username;

    @NotBlank
    @Size(min = 4, message = "Password must be at least 4 chars")
    private String password;

    @NotBlank(message = "Role is required")
    private String role; // should be ROLE_USER or ROLE_DRIVER

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
