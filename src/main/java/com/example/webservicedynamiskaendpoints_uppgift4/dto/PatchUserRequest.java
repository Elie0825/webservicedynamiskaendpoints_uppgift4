package com.example.webservicedynamiskaendpoints_uppgift4.dto;

// ---------------------------------------------------
// DTO – PATCH /users/{id} (partiell uppdatering)
// ---------------------------------------------------
// Alla fält är valfria. Endast de som skickas ändras.
public record PatchUserRequest(
        String username,
        String password,
        Boolean enabled
) { }
