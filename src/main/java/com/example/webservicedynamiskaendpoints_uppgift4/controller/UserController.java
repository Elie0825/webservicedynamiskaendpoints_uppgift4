package com.example.webservicedynamiskaendpoints_uppgift4.controller;


import com.example.webservicedynamiskaendpoints_uppgift4.model.User;
import com.example.webservicedynamiskaendpoints_uppgift4.dto.CreateUserRequest;
import com.example.webservicedynamiskaendpoints_uppgift4.dto.ReplaceUserRequest;
import com.example.webservicedynamiskaendpoints_uppgift4.dto.PatchUserRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/users")
public class UserController {

    // ---------------------------------------------------
    // FÄLT
    // ---------------------------------------------------
    private final List<User> users = new ArrayList<>(List.of(
            new User(1, "User1", "123", true),
            new User(2, "User2", "123", false)
    ));
    private final AtomicLong seq = new AtomicLong(users.size());

    // ---------------------------------------------------
    // GET – Hämta resurser
    // ---------------------------------------------------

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

    // (Extra från uppgiften) GET /users/newUser -> returnera en ny User direkt
    @GetMapping("/newUser")
    public User newUser() { return new User(0, "Benny", "123", true); }

    // (Extra) GET /users/by-username/{username} -> demo av @PathVariable
    @GetMapping("/by-username/{username}")
    public User getByUsername(@PathVariable String username) {
        return new User(0, username, "123", true);
    }

    // ---------------------------------------------------
    // POST – Skapa (JSON body)
    // ---------------------------------------------------

    // POST /users
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<User> create(@RequestBody CreateUserRequest body) {
        long id = seq.incrementAndGet();
        boolean enabled = body.enabled() == null ? true : body.enabled();
        User u = new User(id, body.username(), body.password(), enabled);
        users.add(u);
        return ResponseEntity.status(HttpStatus.CREATED).body(u);
    }

    // ---------------------------------------------------
    // DELETE – Ta bort
    // ---------------------------------------------------

    // DELETE /users/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        boolean removed = users.removeIf(u -> u.id() == id);
        return removed ? ResponseEntity.noContent().build()
                : ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    // ---------------------------------------------------
    // PUT – Ersätt (JSON body, idempotent)
    // ---------------------------------------------------

    // PUT /users/{id}
    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<User> replace(@PathVariable long id,
                                        @RequestBody ReplaceUserRequest body) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).id() == id) {
                boolean enabled = body.enabled() == null ? false : body.enabled(); // enkel default
                User updated = new User(id, body.username(), body.password(), enabled);
                users.set(i, updated);
                return ResponseEntity.ok(updated);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    // ---------------------------------------------------
    // PATCH – Partiell uppdatering (JSON body)
    // ---------------------------------------------------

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
