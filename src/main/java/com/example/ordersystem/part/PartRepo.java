package com.example.ordersystem.part;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PartRepo extends JpaRepository<Part, Long> {
    List<Part> findAll();
    Page<Part> findAllByDeletedFalse(Pageable pageable);
    Part findById(long id);
    Part findByIdAndDeletedFalse(long id);
}