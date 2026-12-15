package com.agrawal.sellerinventory.dto;

import jakarta.validation.constraints.*;
public class RegisterForm {
    @NotNull @Email @Size(max=50)
    private String email;

    @NotNull @Size(min=4,max=50)
    private String username;

    @NotNull @Size(max=8)
    private String password;

    @NotNull
    @Pattern(regexp = "USER|ADMIN", message = "Role should be either User or Admin")
    private String role;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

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
