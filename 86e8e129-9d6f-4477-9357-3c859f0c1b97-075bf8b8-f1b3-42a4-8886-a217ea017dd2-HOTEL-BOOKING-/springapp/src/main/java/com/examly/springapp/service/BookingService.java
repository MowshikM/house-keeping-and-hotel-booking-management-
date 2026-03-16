// src/main/java/com/examly/springapp/service/BookingService.java
package com.examly.springapp.service;

import com.examly.springapp.model.Booking;
import java.util.List;

public interface BookingService {
    Booking create(Booking booking);
    List<Booking> getAll();
    Booking update(Long id, Booking booking);
    void delete(Long id);
}
