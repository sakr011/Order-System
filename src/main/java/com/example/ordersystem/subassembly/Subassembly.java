package com.example.ordersystem.subassembly;

import jakarta.persistence.*;
import lombok.Data;
import java.util.HashMap;
import java.util.Map;

@Table(name = "subassemblies")
@Data
@Entity
public class Subassembly {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false, name = "name", columnDefinition = "VARCHAR(255)", unique = true)
    private String name;

    @ElementCollection
    @CollectionTable(name = "subassembly_parts", joinColumns = @JoinColumn(name = "subassembly_id"))
    @MapKeyJoinColumn(name = "part_id")
    @Column(name = "quantity")
    private Map<Long, Integer> parts = new HashMap<Long, Integer>();

    private boolean deleted;
}

