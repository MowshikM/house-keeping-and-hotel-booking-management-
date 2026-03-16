package com.examly.springapp.service;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.repository.RoomCategoryRepo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoomCategoryServiceImpl implements RoomCategoryService {

    private final RoomCategoryRepo repo;

    public RoomCategoryServiceImpl(RoomCategoryRepo repo) {
        this.repo = repo;
    }

    @Override
    public RoomCategory create(RoomCategory category) {
        return repo.save(category);
    }

    @Override
    public List<RoomCategory> getAll() {
        return repo.findAll();
    }

    @Override
    public Optional<RoomCategory> getById(Long id) {
        return repo.findById(id);
    }

    @Override
    public RoomCategory update(Long id, RoomCategory category) {
        // ensure the same id is used when updating
        category.setCategoryId(id);
        return repo.save(category);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    @Override
    public Page<RoomCategory> getPage(Pageable pageable) {
        // used by /api/room-categories/page/{page}/{size} tests (Day9)
        return repo.findAll(pageable);
    }
}
