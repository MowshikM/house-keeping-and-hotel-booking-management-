// src/main/java/com/examly/springapp/service/RoomServiceImpl.java
package com.examly.springapp.service;

import com.examly.springapp.model.Room;
import com.examly.springapp.repository.RoomRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoomServiceImpl implements RoomService {

    private final RoomRepo repo;

    public RoomServiceImpl(RoomRepo repo) {
        this.repo = repo;
    }

    @Override
    public Room create(Room room) {
        return repo.save(room);
    }

    @Override
    public List<Room> getAll() {
        return repo.findAll();
    }

    @Override
    public Optional<Room> getById(Long id) {
        return repo.findById(id);
    }

    @Override
    public Room update(Long id, Room room) {
        room.setRoomId(id);
        return repo.save(room);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    @Override
    public List<Room> getByCategoryName(String categoryName) {
        return repo.findByRoomCategory_CategoryName(categoryName);
    }

    @Override
    public List<Room> getByRoomNumber(String roomNumber) {
        return repo.findByRoomNumber(roomNumber);
    }
}
