package com.example.demo.dto;

import java.time.Instant;

import com.example.demo.model.UserRole;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserResponse {
    private String id;
    @NotBlank(message = "FirstName is required")
    private String firstName;
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;
    @NotBlank(message = "Password is required")
    @Size(min = 6, max = 10, message = "Password must be between 6 to 10 characters")
    private String password;
    @NotBlank(message = "LastName is required")
    private String lastName;
    private UserRole role = UserRole.USER;
    private Instant createdAt;
    private Instant updatedAt;

}
