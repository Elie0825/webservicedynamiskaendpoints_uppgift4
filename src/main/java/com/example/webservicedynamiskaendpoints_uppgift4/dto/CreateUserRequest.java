package com.example.webservicedynamiskaendpoints_uppgift4.dto;

// ---------------------------------------------------
// DTO – POST /users (skapa ny användare)
// ---------------------------------------------------
// 'enabled' är valfri; controllern sätter true som default om den är null.
public record CreateUserRequest(
        String username,
        String password,
        Boolean enabled
) { }
