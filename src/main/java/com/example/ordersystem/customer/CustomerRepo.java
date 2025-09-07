package com.example.ordersystem.customer;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CustomerRepo extends JpaRepository<Customer, Long> {
    List<Customer> findAll();
    Page<Customer> findAllByDeletedFalse(Pageable pageable);
    Customer findById(long id);
    Customer findByIdAndDeletedFalse(long id);
}