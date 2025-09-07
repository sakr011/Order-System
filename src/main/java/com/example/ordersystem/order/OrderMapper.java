package com.example.ordersystem.order;

import org.springframework.stereotype.Component;
import com.example.ordersystem.common.BaseMapper;

@Component
public class OrderMapper extends BaseMapper<OrderDTO, Order> {

    @Override
    public OrderDTO modelToDTO(Order model) {
        OrderDTO dto = new OrderDTO();
        dto.setId(model.getId());
        dto.setCustomerId(model.getCustomerId());
        dto.setAddressId(model.getAddressId());
        dto.setCreatedDate(model.getCreatedDate());
        dto.setUpdatedDate(model.getUpdatedDate());
        dto.setMachines(model.getMachines());
        return dto;
    }

    @Override
    public Order dtoToModel(OrderDTO dto) {
        Order model = new Order();
        model.setCustomerId(dto.getCustomerId());
        model.setAddressId(dto.getAddressId());
        model.setMachines(dto.getMachines());
        return model;
    }
}
