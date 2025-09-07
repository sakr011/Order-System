package com.example.ordersystem.customer;

import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.*;
import org.springframework.hateoas.RepresentationModel;
import jakarta.validation.constraints.*;

@EqualsAndHashCode(callSuper = true)
@Data
public class CustomerDTO extends RepresentationModel<CustomerDTO> {

    private long id;

    @NotNull(message = "Firstname cannot be null")
    @NotEmpty(message = "Firstname cannot be empty")
    private String firstName;

    @NotNull(message = "Lastname cannot be null")
    @NotEmpty(message = "Lastname cannot be empty")
    private String lastName;

    private Set<Long> addressIds = new HashSet<>();



    public CustomerDTO(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public CustomerDTO() {

    }
}
