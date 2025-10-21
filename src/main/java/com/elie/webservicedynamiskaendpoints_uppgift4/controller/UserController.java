package com.elie.webservicedynamiskaendpoints_uppgift4.controller;

import com.elie.webservicedynamiskaendpoints_uppgift4.model.User;
import com.elie.webservicedynamiskaendpoints_uppgift4.dto.CreateUserRequest;
import com.elie.webservicedynamiskaendpoints_uppgift4.dto.ReplaceUserRequest;
import com.elie.webservicedynamiskaendpoints_uppgift4.dto.PatchUserRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/users")
public class UserController {


    private final List<User> users = new ArrayList<>(List.of(
            new User(1, "User1", "123", true),
            new User(2, "User2", "123", false)
    ));
    private final AtomicLong seq = new AtomicLong(
            users.stream().mapToLong(User::id).max().orElse(0)
    );


    // GET /users -> lista alla användare
    @GetMapping
    public List<User> getAll() { return users; }

    // GET /users/{id} -> hämta en användare på id
    @GetMapping("/{id}")
    public ResponseEntity<User> getOne(@PathVariable long id) {
        return users.stream()
                .filter(u -> u.id() == id)
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // GET /users/newUser -> returnera en ny User direkt (U3)
    @GetMapping("/newUser")
    public User newUser() {
        return new User(0, "Elie", "123", true);
    }

    @GetMapping({"/new", "/new/{username}"})
    public User newUserWithName(@PathVariable(required = false) String username) {
        String name = (username == null || username.isBlank()) ? "Jad" : username;
        return new User(0, name, "123", true);
    }




    // POST /users (JSON-body)
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<User> create(@RequestBody CreateUserRequest body) {
        long id = seq.incrementAndGet();
        boolean enabled = body.enabled() == null ? true : body.enabled();
        User u = new User(id, body.username(), body.password(), enabled);
        users.add(u);
        return ResponseEntity.status(HttpStatus.CREATED).body(u);
    }

    // POST /users/param?username=... (RequestParam-variant enligt uppgift)
    @PostMapping("/param")
    public ResponseEntity<User> addParam(@RequestParam String username) {
        long id = seq.incrementAndGet();
        User u = new User(id, username, "123", true);
        users.add(u);
        return ResponseEntity.status(HttpStatus.CREATED).body(u);
    }


    // DELETE /users/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        boolean removed = users.removeIf(u -> u.id() == id);
        return removed ? ResponseEntity.noContent().build()
                : ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }



    // PUT /users/{id}
    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<User> replace(@PathVariable long id,
                                        @RequestBody ReplaceUserRequest body) {
        // Basvalidering: PUT ska ha alla fält
        if (body.username() == null || body.password() == null || body.enabled() == null)
            return ResponseEntity.badRequest().build();

        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).id() == id) {
                User updated = new User(id, body.username(), body.password(), body.enabled());
                users.set(i, updated);
                return ResponseEntity.ok(updated);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }



    // PATCH /users/{id}
    @PatchMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<User> patch(@PathVariable long id,
                                      @RequestBody PatchUserRequest body) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).id() == id) {
                User cur = users.get(i);
                User patched = new User(
                        cur.id(),
                        body.username() != null ? body.username() : cur.username(),
                        body.password() != null ? body.password() : cur.password(),
                        body.enabled()  != null ? body.enabled()  : cur.enabled()
                );
                users.set(i, patched);
                return ResponseEntity.ok(patched);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
