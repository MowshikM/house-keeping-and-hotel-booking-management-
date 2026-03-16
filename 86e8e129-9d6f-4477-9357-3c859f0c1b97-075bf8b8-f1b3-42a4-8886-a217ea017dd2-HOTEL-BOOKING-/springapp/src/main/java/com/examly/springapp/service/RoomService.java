// src/main/java/com/examly/springapp/service/RoomService.java
package com.examly.springapp.service;

import com.examly.springapp.model.Room;

import java.util.List;
import java.util.Optional;

public interface RoomService {
    Room create(Room room);
    List<Room> getAll();
    Optional<Room> getById(Long id);
    Room update(Long id, Room room);
    void delete(Long id);

    List<Room> getByCategoryName(String categoryName);
    List<Room> getByRoomNumber(String roomNumber);
}
