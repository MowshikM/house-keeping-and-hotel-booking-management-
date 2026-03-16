// src/main/java/com/examly/springapp/service/GuestServiceImpl.java
package com.examly.springapp.service;

import com.examly.springapp.model.Guest;
import com.examly.springapp.repository.GuestRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GuestServiceImpl implements GuestService {

    private final GuestRepo repo;

    public GuestServiceImpl(GuestRepo repo) {
        this.repo = repo;
    }

    @Override
    public Guest create(Guest guest) {
        return repo.save(guest);
    }

    @Override
    public List<Guest> getAll() {
        return repo.findAll();
    }

    @Override
    public Optional<Guest> getById(Long id) {
        return repo.findById(id);
    }

    @Override
    public Guest update(Long id, Guest guest) {
        guest.setGuestId(id);
        return repo.save(guest);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    @Override
    public List<Guest> getByPhone(String phone) {
        return repo.findByPhone(phone);
    }

    @Override
    public List<Guest> getByEmail(String email) {
        return repo.findByEmail(email);
    }
}
