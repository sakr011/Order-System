package com.example.ordersystem.customer;

import jakarta.persistence.*;
import lombok.Data;
import java.util.*;
import com.example.ordersystem.address.*;


@Table(name = "customers")
@Data
@Entity
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false, name = "first_name", columnDefinition = "VARCHAR(255)", unique = true)
    private String firstName;

    @Column(nullable = false, name = "last_name", columnDefinition = "VARCHAR(255)", unique = true)
    private String lastName;

    @ManyToMany
    @JoinTable(
            name = "customer_address",
            joinColumns = @JoinColumn(name = "customer_id"),
            inverseJoinColumns = @JoinColumn(name = "address_id")
    )
   private Set <Address> addresses = new HashSet<>();

    private boolean deleted;
}
