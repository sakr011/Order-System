package com.example.ordersystem.machine;

import java.util.HashMap;
import java.util.Map;

import jakarta.persistence.*;
import lombok.Data;

@Table(name = "machines")
@Data
@Entity
public class Machine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false, name = "name", columnDefinition = "VARCHAR(255)", unique = true)
    private String name;

    @ElementCollection
    @CollectionTable(name = "machine_subassemblies", joinColumns = @JoinColumn(name = "machine_id"))
    @MapKeyJoinColumn(name = "subassembly_id")
    @Column(name = "quantity")
    private Map<Long, Integer> subassemblies = new HashMap<Long, Integer>();

    private boolean deleted;
}

