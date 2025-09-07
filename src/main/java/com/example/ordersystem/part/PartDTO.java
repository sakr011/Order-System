package com.example.ordersystem.part;

import org.springframework.hateoas.RepresentationModel;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class PartDTO extends RepresentationModel<PartDTO> {

    private long id;

    @NotNull(message = "Name cannot be null")
    @NotEmpty(message = "Name cannot be empty")
    private String name;

    public PartDTO(String partName) {
        this.name = partName;
    }

    public PartDTO() {

    }
}
