package com.example.ordersystem.part;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.ordersystem.common.BaseComponent;
import org.springframework.hateoas.Link;
import jakarta.validation.Valid;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/api/parts")
public class PartController extends BaseComponent {

    private final PartService partService;

    public PartController(PartService partService){
        this.partService = partService;
    }

    @PostMapping
    public ResponseEntity<?> createPart(@RequestBody @Valid PartDTO partDTO) {
        LOGGER.info("Calling " + this.getClass().toString() + " Method: createPart()");

        PartDTO dto = partService.createPart(partDTO);
        return ResponseEntity
                .ok()
                .body(dto);
    }

    @GetMapping
    public ResponseEntity<Page<PartDTO>> getAllParts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<PartDTO> parts = partService.getAllParts(PageRequest.of(page, size));
        return ResponseEntity.ok(parts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PartDTO> getPartById(@PathVariable long id) {
        LOGGER.info("Calling " + this.getClass().toString() + " Method: getPartById() with ID: " + id);

        PartDTO dto = partService.getPartById(id);
        addLinks(dto);
        return ResponseEntity
                .ok()
                .body(dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePart(@PathVariable long id) {

        LOGGER.info("Calling " + this.getClass().toString() + " Method: deletePart()");

        partService.deletePart(id);
        return ResponseEntity
                .ok()
                .body("Successfully deleted");
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updatePart(@PathVariable long id, @RequestBody PartDTO partDTO) {

        LOGGER.info("Calling " + this.getClass().toString() + " Method: updatePart()");

        PartDTO updatedPart = partService.updatePart(id, partDTO);
        if (updatedPart != null) {
            return ResponseEntity.ok().body(updatedPart);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    private void addLinks(PartDTO dto) {
        dto.add(getSelfLink(dto.getId()));
    }

    private Link getSelfLink(long id) {
        return linkTo(methodOn(PartController.class)
                .getPartById(id))
                .withSelfRel();
    }
}