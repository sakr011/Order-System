package com.example.ordersystem.order;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.hateoas.Link;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.ordersystem.common.BaseComponent;
import com.example.ordersystem.customer.CustomerController;
import com.example.ordersystem.machine.MachineController;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/api/orders")
public class OrderController extends BaseComponent {

    private final OrderService orderService;

    public OrderController(OrderService orderService){
        this.orderService = orderService;
    }


    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody @Valid OrderDTO orderDTO) {
        LOGGER.info("Calling " + this.getClass().toString() + " Method: createOrder()");

        OrderDTO dto = orderService.createOrder(orderDTO);

        return ResponseEntity
                .ok()
                .body(dto);
    }

    @GetMapping
    public ResponseEntity<Page<OrderDTO>> getAllOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<OrderDTO> orders = orderService.getAllOrders(PageRequest.of(page, size));
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderDTO> getOrderById(@PathVariable long id) {
        LOGGER.info("Calling " + this.getClass().toString() + " Method: getOrderById() with ID: " + id);

        OrderDTO dto = orderService.getOrderById(id);
        addLinks(dto);
        return ResponseEntity
                .ok()
                .body(dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteOrder(@PathVariable long id) {

        LOGGER.info("Calling " + this.getClass().toString() + " Method: deleteOrder()");

        orderService.deleteOrder(id);
        return ResponseEntity
                .ok()
                .body("Successfully deleted");
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateOrder(@PathVariable long id, @RequestBody OrderDTO orderDTO) {

        LOGGER.info("Calling " + this.getClass().toString() + " Method: updateOrder()");

        OrderDTO updatedOrder = orderService.updateOrder(id, orderDTO);
        if (updatedOrder != null) {
            return ResponseEntity.ok().body(updatedOrder);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    private void addLinks(OrderDTO dto) {
        dto.add(getSelfLink(dto.getId()));
        dto.add(getCustomerLink(dto.getCustomerId()));
        for (Long machineId : dto.getMachines().keySet()) {
            dto.add(getMachineLink(machineId));
        }
    }

    private Link getSelfLink(long id) {
        return linkTo(methodOn(OrderController.class)
                .getOrderById(id))
                .withSelfRel();
    }

    private Link getCustomerLink(long customerId) {
        return linkTo(methodOn(CustomerController.class)
                .getCustomerById(customerId))
                .withRel("customer");
    }

    private Link getMachineLink(long machineId) {
        return linkTo(methodOn(MachineController.class)
                .getMachineById(machineId))
                .withRel("machine");
    }
}
