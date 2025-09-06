package com.example.webservicedynamiskaendpoints_uppgift4.model;

// ---------------------------------------------------
// MODELL (Record)
// ---------------------------------------------------

// Record ger automatiskt konstruktor, getters, equals/hashCode & toString.
public record User(
        long id,
        String username,
        String password,
        boolean enabled
) { }
