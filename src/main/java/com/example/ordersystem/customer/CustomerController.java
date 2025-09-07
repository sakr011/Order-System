package com.example.ordersystem.customer;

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
@RequestMapping("/api/customers")
public class CustomerController extends BaseComponent{
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }


   @PostMapping
    public ResponseEntity<CustomerDTO> createCustomer(@RequestBody @Valid CustomerDTO customerDTO) {

        LOGGER.info("Calling " + this.getClass().toString() + " Method: createCustomer()");

        CustomerDTO dto = customerService.createCustomer(customerDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(dto);
    }

    @GetMapping
    public ResponseEntity<Page<CustomerDTO>> getAllCustomers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<CustomerDTO> customers = customerService.getAllCustomers(PageRequest.of(page, size));
        return ResponseEntity.ok(customers);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerDTO> getCustomerById(@PathVariable long id) {

        LOGGER.info("Calling " + this.getClass().toString() + " Method: getCustomerById()");

        CustomerDTO dto = customerService.getCustomerById(id);

        addLinks(dto);
        return ResponseEntity
                .ok()
                .body(dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCustomer(@PathVariable long id) {

        LOGGER.info("Calling " + this.getClass().toString() + " Method: deleteCustomer()");

        customerService.deleteCustomer(id);
        return ResponseEntity
                .ok()
                .body("Successfully deleted");
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCustomer(@PathVariable long id, @RequestBody CustomerDTO customerDTO) {

        LOGGER.info("Calling " + this.getClass().toString() + " Method: updateCustomer()");

        CustomerDTO updatedCustomer = customerService.updateCustomer(id, customerDTO);
        if (updatedCustomer != null) {
            return ResponseEntity.ok().body(updatedCustomer);
        } else {
            return ResponseEntity.notFound().build();
        }
    }


    private void addLinks(CustomerDTO dto) {
        dto.add(getSelfLink(dto.getId()));
    }

    private Link getSelfLink(long id) {
        return linkTo(methodOn(CustomerController.class)
                .getCustomerById(id))
                .withSelfRel();
    }
}
