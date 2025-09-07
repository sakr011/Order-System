package com.example.ordersystem.order;

import jakarta.persistence.*;
import lombok.Data;
import java.util.Map;
import java.time.LocalDateTime;
import java.util.HashMap;
import com.example.ordersystem.customer.*;

@Table(name = "orders")
@Data
@Entity
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false, name = "customer_id", columnDefinition = "BIGINT")
    private long customerId;

    @Column(nullable = false, name = "address_id", columnDefinition = "BIGINT")
    private long addressId;

    @Column(nullable = false, name = "created_date", columnDefinition = "TIMESTAMP")
    private LocalDateTime createdDate;

    @Column(nullable = true, name = "updated_date", columnDefinition = "TIMESTAMP")
    private LocalDateTime updatedDate;

    @ElementCollection
    @CollectionTable(name = "order_machines", joinColumns = @JoinColumn(name = "order_id"))
    @MapKeyJoinColumn(name = "machine_id")
    @Column(name = "quantity")
    private Map<Long, Integer> machines = new HashMap<Long, Integer>();

    @ManyToOne
    @JoinColumn(name = "fk_customer_id")
    private Customer customer;

    private boolean deleted;
}
