package com.example.ordersystem.address;

import java.util.*;
import jakarta.persistence.*;
import lombok.Data;
import com.example.ordersystem.customer.*;

@Table(name = "addresses")
@Data
@Entity
public class Address {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String street;

    @ManyToMany(mappedBy = "addresses")
    private Set<Customer> customers = new HashSet<>();

    private boolean deleted;
}
