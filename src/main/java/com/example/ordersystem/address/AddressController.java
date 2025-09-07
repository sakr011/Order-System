package com.example.ordersystem.address;

import com.example.ordersystem.common.BaseComponent;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.hateoas.Link;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;


@RestController
@RequestMapping("/api/addresses")
public class AddressController extends BaseComponent {

    private final AddressService addressService;

    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    @PostMapping
    public ResponseEntity<AddressDTO> createAddress(@RequestBody @Valid AddressDTO addressDTO) {

        LOGGER.info("Calling " + this.getClass().toString() + " Method: createAddress()");

        AddressDTO dto = addressService.createAddress(addressDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(dto);
    }

    @GetMapping
    public ResponseEntity<Page<AddressDTO>> getAllAddresses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<AddressDTO> addresses = addressService.getAllAddresses(PageRequest.of(page, size));
        return ResponseEntity.ok(addresses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AddressDTO> getAddressById(@PathVariable long id) {

        LOGGER.info("Calling " + this.getClass().toString() + " Method: getAddressById()");

        AddressDTO dto = addressService.getAddressById(id);

        addLinks(dto);
        return ResponseEntity
                .ok()
                .body(dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAddress(@PathVariable long id) {

        LOGGER.info("Calling " + this.getClass().toString() + " Method: deleteAddress()");

        addressService.deleteAddress(id);
        return ResponseEntity
                .ok()
                .body("Successfully deleted");
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateAddress(@PathVariable long id, @RequestBody AddressDTO addressDTO) {

        LOGGER.info("Calling " + this.getClass().toString() + " Method: updateAddress()");

        AddressDTO updatedAddress = addressService.updateAddress(id, addressDTO);
        if (updatedAddress != null) {
            return ResponseEntity.ok().body(updatedAddress);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    private void addLinks(AddressDTO dto) {
        dto.add(getSelfLink(dto.getId()));
    }

    private Link getSelfLink(long id) {
        return linkTo(methodOn(AddressController.class)
                .getAddressById(id))
                .withSelfRel();
    }
}
