package com.example.ordersystem.order;

import com.example.ordersystem.common.BaseComponent;
import com.example.ordersystem.customer.CustomerRepo;
import com.example.ordersystem.machine.MachineRepo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.webjars.NotFoundException;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class OrderService extends BaseComponent {

    private final OrderRepo orderRepo;
    private final OrderMapper orderMapper;
    private final CustomerRepo customerRepo;
    private final MachineRepo machineRepo;

    public OrderService(OrderRepo orderRepo, OrderMapper orderMapper, CustomerRepo customerRepo, MachineRepo machineRepo) {
        this.orderRepo = orderRepo;
        this.orderMapper = orderMapper;
        this.customerRepo = customerRepo;
        this.machineRepo = machineRepo;
    }

    public Page<OrderDTO> getAllOrders(Pageable pageable) {
        Page<Order> parts = orderRepo.findAllByDeletedFalse(pageable);
        return parts.map(orderMapper::modelToDTO);
    }

    public OrderDTO getOrderById(long id) {
        Order order = orderRepo.findByIdAndDeletedFalse(id);

        if (order == null) {
            throw new NotFoundException(String.format(ORDER_NOT_FOUND_ERROR, id));
        }
        return orderMapper.modelToDTO(order);
    }

    public OrderDTO getOrderByIdOld(long id) {
        Order order = orderRepo.findById(id);

        if (order == null) {
            throw new NotFoundException(String.format(ORDER_NOT_FOUND_ERROR, id));
        }

        return orderMapper.modelToDTO(order);
    }

    public OrderDTO createOrder(OrderDTO orderDTO) {
        if (customerRepo.findById(orderDTO.getCustomerId()) == null) {
            throw new NotFoundException(String.format(CUSTOMER_NOT_FOUND_ERROR, orderDTO.getCustomerId()));
        }
        for (Long machineId : orderDTO.getMachines().keySet()) {
            if (machineRepo.findById(machineId).isEmpty()) {
                throw new NotFoundException(String.format(MACHINE_NOT_FOUND_ERROR, machineId));
            }
        }

        Order order = new Order();
        order.setCustomerId(orderDTO.getCustomerId());
        order.setCreatedDate(LocalDateTime.now());
        order.setMachines(orderDTO.getMachines());

        return orderMapper.modelToDTO(orderRepo.save(order));
    }

    public void deleteOrder(long id)  {
        Order order = orderRepo.findById(id);

        if (order != null) {
            if (order.isDeleted()) {
                throw new RuntimeException(String.format(ORDER_DELETION_EXCEPTION, id));
            }
            order.setDeleted(true);
            orderRepo.save(order);
        } else {
            throw new NotFoundException(String.format(ORDER_NOT_FOUND_ERROR, id));
        }
    }

    public OrderDTO updateOrder(Long id, OrderDTO dto) {
        Optional<Order> orderOptional = orderRepo.findById(id);

        if (orderOptional.isPresent()) {
            Order order = orderOptional.get();
            if (order.isDeleted()) {
                throw new NotFoundException(String.format(ORDER_NOT_FOUND_ERROR, id));
            }

            order.setMachines(dto.getMachines());
            orderRepo.save(order);
            return orderMapper.modelToDTO(order);
        } else {
            throw new NotFoundException(String.format(ORDER_NOT_FOUND_ERROR, id));
        }
    }
}