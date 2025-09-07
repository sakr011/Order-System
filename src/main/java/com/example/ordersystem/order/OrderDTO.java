package com.example.ordersystem.order;

import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDateTime;
import java.util.*;
import org.springframework.hateoas.RepresentationModel;
import jakarta.validation.constraints.*;

@EqualsAndHashCode(callSuper = true)
@Data
public class OrderDTO extends RepresentationModel<OrderDTO> {

    private long id;

    @NotNull(message = "Customer ID cannot be null")
    private long customerId;

    @NotNull(message = "Address ID cannot be null")
    private long addressId;

    private LocalDateTime createdDate;

    private LocalDateTime updatedDate;

    @Size(min = 1, message = "At least one machine must be specified")
    private Map<Long, @Min(value = 1, message = "Quantity must be at least 1") Integer>
     machines = new HashMap<>();
}
