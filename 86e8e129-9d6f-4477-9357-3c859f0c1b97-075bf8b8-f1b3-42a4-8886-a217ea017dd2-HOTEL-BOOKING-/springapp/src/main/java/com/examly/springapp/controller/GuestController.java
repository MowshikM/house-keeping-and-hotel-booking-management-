// src/main/java/com/examly/springapp/controller/GuestController.java
package com.examly.springapp.controller;

import com.examly.springapp.model.Guest;
import com.examly.springapp.service.GuestService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/guests")
public class GuestController {

    private final GuestService service;

    public GuestController(GuestService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Guest> create(@RequestBody Guest guest) {
        Guest saved = service.create(guest);
        return new ResponseEntity<>(saved, HttpStatus.CREATED); 
    }

    @GetMapping
    public ResponseEntity<List<Guest>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Guest> getById(@PathVariable Long id) {
        Optional<Guest> opt = service.getById(id);
        return opt.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Guest> update(@PathVariable Long id, @RequestBody Guest guest) {
        Guest updated = service.update(id, guest);
        return ResponseEntity.ok(updated);
    }

    
    @GetMapping("/phone/{phone}")
    public ResponseEntity<?> getByPhone(@PathVariable String phone) {
        List<Guest> list = service.getByPhone(phone);
        if (list == null || list.isEmpty()) {
            
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body("No guest found with phone: " + phone);
        }
        return ResponseEntity.ok(list);
    }

    
    @GetMapping("/email/{email}")
    public ResponseEntity<List<Guest>> getByEmail(@PathVariable String email) {
        List<Guest> list = service.getByEmail(email);
        return ResponseEntity.ok(list);
    }
}
