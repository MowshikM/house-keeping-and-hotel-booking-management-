// src/main/java/com/examly/springapp/service/GuestService.java
package com.examly.springapp.service;

import com.examly.springapp.model.Guest;

import java.util.List;
import java.util.Optional;

public interface GuestService {
    Guest create(Guest guest);
    List<Guest> getAll();
    Optional<Guest> getById(Long id);
    Guest update(Long id, Guest guest);
    void delete(Long id);

    List<Guest> getByPhone(String phone);
    List<Guest> getByEmail(String email);
}
