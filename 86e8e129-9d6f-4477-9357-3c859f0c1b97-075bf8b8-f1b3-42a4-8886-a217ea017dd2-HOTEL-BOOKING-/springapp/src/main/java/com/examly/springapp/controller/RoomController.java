// src/main/java/com/examly/springapp/controller/RoomController.java
package com.examly.springapp.controller;

import com.examly.springapp.model.Room;
import com.examly.springapp.service.RoomService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    private final RoomService service;

    public RoomController(RoomService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Room> create(@RequestBody Room room) {
        Room saved = service.create(room);
        return new ResponseEntity<>(saved, HttpStatus.CREATED); // Day10 expects 201
    }

    @GetMapping
    public ResponseEntity<List<Room>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Room> getById(@PathVariable Long id) {
        Optional<Room> opt = service.getById(id);
        return opt.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Room> update(@PathVariable Long id, @RequestBody Room room) {
        Room updated = service.update(id, room);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // Day12_testGetRoomsByCategoryName
    @GetMapping("/category/{name}")
    public ResponseEntity<List<Room>> getByCategory(@PathVariable("name") String categoryName) {
        List<Room> list = service.getByCategoryName(categoryName);
        return ResponseEntity.ok(list);
    }

    // Day12_testGetRoomByNumber & _NotFound
    @GetMapping("/number/{number}")
    public ResponseEntity<?> getByNumber(@PathVariable("number") String number) {
        List<Room> list = service.getByRoomNumber(number);
        if (list == null || list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No room found with number: " + number);
        }
        return ResponseEntity.ok(list);
    }
}
