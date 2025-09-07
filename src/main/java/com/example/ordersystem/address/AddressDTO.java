package com.example.ordersystem.address;

import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.*;
import org.springframework.hateoas.RepresentationModel;
import jakarta.validation.constraints.*;

@EqualsAndHashCode(callSuper = true)
@Data

public class AddressDTO extends RepresentationModel<AddressDTO> {

    private long id;

    @NotNull(message = "Street cannot be null")
    @NotEmpty(message = "Street cannot be empty")
    private String street;

    @Size(min = 1, message = "At least one customer must be specified")
    private Set<Long> customerIds = new HashSet<>();

    public AddressDTO(String streetName) {
        this.street = streetName;
    }
    public AddressDTO() {

    }
}
