// src/main/java/com/examly/springapp/service/BookingServiceImpl.java
package com.examly.springapp.service;

import com.examly.springapp.model.Booking;
import com.examly.springapp.repository.BookingRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepo repo;

    public BookingServiceImpl(BookingRepo repo) {
        this.repo = repo;
    }

    @Override
    public Booking create(Booking booking) {
        return repo.save(booking);
    }

    @Override
    public List<Booking> getAll() {
        return repo.findAll();
    }

    @Override
    public Booking update(Long id, Booking booking) {
        booking.setId(id);
        return repo.save(booking);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
