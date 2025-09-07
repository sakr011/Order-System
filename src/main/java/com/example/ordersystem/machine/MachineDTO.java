package com.example.ordersystem.machine;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.*;
import org.springframework.hateoas.RepresentationModel;
import jakarta.validation.constraints.*;

@EqualsAndHashCode(callSuper = true)
@Data
public class MachineDTO extends RepresentationModel<MachineDTO> {

    private long id;

    @NotNull(message = "Name cannot be null")
    @NotEmpty(message = "Name cannot be empty")
    private String name;

    @Size(min = 1, message = "At least one subassembly must be specified")
    private Map<Long, @Min(value = 1, message = "Quantity must be at least 1") Integer>
     subassemblies = new HashMap<>();

    public MachineDTO(String machineName) {
        this.name = machineName;
    }

    public MachineDTO() {

    }
}
