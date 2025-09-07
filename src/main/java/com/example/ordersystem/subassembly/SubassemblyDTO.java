package com.example.ordersystem.subassembly;

import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.*;
import org.springframework.hateoas.RepresentationModel;
import jakarta.validation.constraints.*;

@EqualsAndHashCode(callSuper = true)
@Data
public class SubassemblyDTO extends RepresentationModel<SubassemblyDTO> {

    private long id;

    @NotNull(message = "Name cannot be null")
    @NotEmpty(message = "Name cannot be empty")
    private String name;

    @Size(min = 1, message = "At least one part must be specified")
    private Map<Long, @Min(value = 1, message = "Quantity must be at least 1") Integer> parts = new HashMap<>();

    public SubassemblyDTO(String subassemblyName) {
        this.name = subassemblyName;
    }

    public SubassemblyDTO() {

    }
}
