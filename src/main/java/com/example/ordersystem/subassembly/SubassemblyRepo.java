package com.example.ordersystem.subassembly;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SubassemblyRepo extends JpaRepository<Subassembly, Long> {
    List<Subassembly> findAll();
    List<Subassembly> findAllByDeletedFalse();
    Subassembly findById(long id);
    Subassembly findByIdAndDeletedFalse(long id);
}