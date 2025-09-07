package com.example.ordersystem.subassembly;

import com.example.ordersystem.common.BaseComponent;
import com.example.ordersystem.part.PartController;
import jakarta.validation.Valid;
import org.springframework.hateoas.Link;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/api/subassemblies")
public class SubassemblyController extends BaseComponent {

    private final SubassemblyService subassemblyService;

    public SubassemblyController(SubassemblyService subassemblyService) {
        this.subassemblyService = subassemblyService;
    }

    @PostMapping
    public ResponseEntity<?> createSubassembly(@RequestBody @Valid SubassemblyDTO subassemblyDTO) {
        LOGGER.info("Calling " + this.getClass().toString() + " Method: createSubassembly()");

        SubassemblyDTO dto = subassemblyService.createSubassembly(subassemblyDTO);

        return ResponseEntity
                .ok()
                .body(dto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SubassemblyDTO> getSubassemblyById(@PathVariable long id) {
        LOGGER.info("Calling " + this.getClass().toString() + " Method: getSubassemblyById() with ID: " + id);

        SubassemblyDTO dto = subassemblyService.getSubassemblyById(id);
        addLinks(dto);
        return ResponseEntity
                .ok()
                .body(dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteSubassembly(@PathVariable long id) {

        LOGGER.info("Calling " + this.getClass().toString() + " Method: deleteSubassembly()");

        subassemblyService.deleteSubassembly(id);
        return ResponseEntity
                .ok()
                .body("Successfully deleted");
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateSubassembly(@PathVariable long id, @RequestBody SubassemblyDTO subassemblyDTO) {

        LOGGER.info("Calling " + this.getClass().toString() + " Method: updateSubassembly()");

        SubassemblyDTO updatedSubassembly = subassemblyService.updateSubassembly(id, subassemblyDTO);
        if (updatedSubassembly != null) {
            return ResponseEntity.ok().body(updatedSubassembly);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    private void addLinks(SubassemblyDTO dto) {
        dto.add(getSelfLink(dto.getId()));
        for (Long partId : dto.getParts().keySet()) {
            dto.add(getPartLink(partId));
        }
    }

    private Link getSelfLink(long id) {
        return linkTo(methodOn(SubassemblyController.class)
                .getSubassemblyById(id))
                .withSelfRel();
    }

    private Link getPartLink(long partId) {
        return linkTo(methodOn(PartController.class)
                .getPartById(partId))
                .withRel("part");
    }

}
