package com.example.ordersystem.part;

import jakarta.persistence.*;
import lombok.Data;

@Table(name = "parts")
@Data
@Entity
public class Part {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false, name = "name", columnDefinition = "VARCHAR(255)", unique = true)
    private String name;

    @Column(nullable = false, name = "deleted", columnDefinition = "BOOLEAN default false")
    private boolean deleted;
}
