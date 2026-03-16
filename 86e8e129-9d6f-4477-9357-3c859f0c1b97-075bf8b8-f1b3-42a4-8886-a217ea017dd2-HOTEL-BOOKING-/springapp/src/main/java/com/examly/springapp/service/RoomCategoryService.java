package com.examly.springapp.service;

import com.examly.springapp.model.RoomCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface RoomCategoryService {

    RoomCategory create(RoomCategory category);

    List<RoomCategory> getAll();

    Optional<RoomCategory> getById(Long id);

    RoomCategory update(Long id, RoomCategory category);

    void delete(Long id);

    Page<RoomCategory> getPage(Pageable pageable);
}
