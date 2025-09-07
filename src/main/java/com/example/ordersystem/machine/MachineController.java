package com.example.ordersystem.machine;

import com.example.ordersystem.common.BaseComponent;
import com.example.ordersystem.subassembly.SubassemblyController;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.hateoas.Link;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/api/machines")
public class MachineController extends BaseComponent {
    private final MachineService machineService;

    public MachineController(MachineService machineService) {
        this.machineService = machineService;
    }

    @PostMapping
    public ResponseEntity<?> createMachine(@RequestBody @Valid MachineDTO machineDTO) {
        LOGGER.info("Calling " + this.getClass().toString() + " Method: createMachine()");

        MachineDTO dto = machineService.createMachine(machineDTO);
        return ResponseEntity
                .ok()
                .body(dto);
    }

    @GetMapping
    public ResponseEntity<Page<MachineDTO>> getAllMachines(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<MachineDTO> machines = machineService.getAllMachines(PageRequest.of(page, size));
        return ResponseEntity.ok(machines);
    }


    @GetMapping("/{id}")
    public ResponseEntity<MachineDTO> getMachineById(@PathVariable long id) {
        LOGGER.info("Calling " + this.getClass().toString() + " Method: getMachineById() with ID: " + id);

        MachineDTO dto = machineService.getMachineById(id);
        addLinks(dto);
        return ResponseEntity
                .ok()
                .body(dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMachine(@PathVariable long id) {

        LOGGER.info("Calling " + this.getClass().toString() + " Method: deleteMachine()");

        machineService.deleteMachine(id);
        return ResponseEntity
                .ok()
                .body("Successfully deleted");
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateMachine(@PathVariable long id, @RequestBody MachineDTO machineDTO) {

        LOGGER.info("Calling " + this.getClass().toString() + " Method: updateMachine()");

        MachineDTO updatedMachine = machineService.updateMachine(id, machineDTO);
        if (updatedMachine != null) {
            return ResponseEntity.ok().body(updatedMachine);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    private void addLinks(MachineDTO dto) {
        dto.add(getSelfLink(dto.getId()));
        for (Long subassemblyId : dto.getSubassemblies().keySet()) {
            dto.add(getSubassemblyLink(subassemblyId));
        }
    }

    private Link getSelfLink(long id) {
        return linkTo(methodOn(MachineController.class)
                .getMachineById(id))
                .withSelfRel();
    }

    private Link getSubassemblyLink(long subassemblyId) {
        return linkTo(methodOn(SubassemblyController.class)
                .getSubassemblyById(subassemblyId))
                .withRel("subassembly");
    }

}
