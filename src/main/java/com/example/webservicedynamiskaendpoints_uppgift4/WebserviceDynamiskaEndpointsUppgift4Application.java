package com.example.webservicedynamiskaendpoints_uppgift4;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// ---------------------------------------------------
// BOOTSTRAP / STARTPUNKT
// ---------------------------------------------------
// @SpringBootApplication gör component scanning i det här paketet
// och alla underpaket, så UserController hittas automatiskt.
@SpringBootApplication
public class WebserviceDynamiskaEndpointsUppgift4Application {

    public static void main(String[] args) {

        SpringApplication.run(WebserviceDynamiskaEndpointsUppgift4Application.class, args);
    }
}
