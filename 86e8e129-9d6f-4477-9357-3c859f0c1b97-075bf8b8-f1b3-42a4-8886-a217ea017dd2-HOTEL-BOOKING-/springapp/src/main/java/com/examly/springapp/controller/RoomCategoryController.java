package com.examly.springapp.controller;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.service.RoomCategoryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/room-categories")
public class RoomCategoryController {

    private final RoomCategoryService service;

    public RoomCategoryController(RoomCategoryService service) {
        this.service = service;
    }

    // CREATE category
    @PostMapping
    public ResponseEntity<RoomCategory> create(
            @RequestBody(required = false) RoomCategory category) {

        // Day6_testCreateCategory_NoBody_StatusBadRequest
        if (category == null) {
            return ResponseEntity.badRequest().build();
        }

        RoomCategory saved = service.create(category);
        // Day8_testAddRoomCategory expects 201 + JSON with categoryName = "Deluxe"
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // GET all categories
    @GetMapping
    public ResponseEntity<List<RoomCategory>> getAll() {
        List<RoomCategory> list = service.getAll();

        // Day6_testGetAllCategories_StatusNoContent (when DB empty)
        if (list == null || list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        // Day8_testGetAllRoomCategories expects 200 and first element categoryName = "Deluxe"
        return ResponseEntity.ok(list);
    }

    // GET category by id
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Optional<RoomCategory> opt = service.getById(id);

        if (opt.isEmpty()) {
            // Day6_testGetCategoryById_StatusNotFound
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Room category not found");
        }

        // Day8_testGetRoomCategoryById expects 200 + JSON with categoryName = "Deluxe"
        return ResponseEntity.ok(opt.get());
    }
    // UPDATE category by id
@PutMapping("/{id}")
public ResponseEntity<RoomCategory> update(
@PathVariable Long id,
@RequestBody RoomCategory category) {

RoomCategory updated = service.update(id, category);
// Day8_testUpdateRoomCategory expects 200 + JSON with categoryName = "Premium"
return ResponseEntity.ok(updated);
}

// DELETE category by id
@DeleteMapping("/{id}")
public ResponseEntity<Void> delete(@PathVariable Long id) {
service.delete(id);
return ResponseEntity.noContent().build();
}


// /api/room-categories/page/{page}/{size}
@GetMapping("/page/{page}/{size}")
public ResponseEntity<Page<RoomCategory>> getPage(
@PathVariable int page,
@PathVariable int size) {

Pageable pageable = PageRequest.of(page, size);
Page<RoomCategory> result = service.getPage(pageable);

// Tests verify:
// $.pageable.pageNumber == page
// $.pageable.pageSize == size
// $.pageable.sort and $.pageable.sort.sorted
// $.content is array, $.totalElements, $.totalPages exist
return ResponseEntity.ok(result);
}
}

    