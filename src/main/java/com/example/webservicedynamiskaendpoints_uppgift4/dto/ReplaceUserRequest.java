package com.example.webservicedynamiskaendpoints_uppgift4.dto;

// ---------------------------------------------------
// DTO – PUT /users/{id} (ersätter hela resursen)
// ---------------------------------------------------
// Alla fält ska skickas vid PUT. Om 'enabled' blir null

public record ReplaceUserRequest(
        String username,
        String password,
        Boolean enabled
) { }
