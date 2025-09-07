package com.example.ordersystem.machine;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MachineRepo extends JpaRepository<Machine, Long> {
    List<Machine> findAll();
    Page<Machine> findAllByDeletedFalse(Pageable pageable);
    Machine findById(long id);
    Machine findByIdAndDeletedFalse(long id);
}