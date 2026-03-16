// src/main/java/com/examly/springapp/repository/RoomRepo.java
package com.examly.springapp.repository;

import com.examly.springapp.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomRepo extends JpaRepository<Room, Long> {

    List<Room> findByRoomCategory_CategoryName(String categoryName); // Day12 rooms by category

    List<Room> findByRoomNumber(String roomNumber); // Day12 room by number
}
