package com.example.ordersystem.address;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AddressRepo extends JpaRepository<Address, Long> {
    List<Address> findAll();
    Page<Address> findAllByDeletedFalse(Pageable pageable);
    Address findById(long id);
    Address findByIdAndDeletedFalse(long id);
}
