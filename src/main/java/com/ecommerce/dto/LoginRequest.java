package com.ecommerce.dto;

import com.ecommerce.entity.Role;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record LoginRequest(
        @NotBlank(message = "plz enter the name")
        String name,

        @Email(message = "Invalid email format")
        String email,

        @NotBlank(message = "Password cannot be blank")
        String password,

        @JsonProperty("role")
        @NotNull(message = "Role is required")
        Role role   // ADMIN or USER
) {}
