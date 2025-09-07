package com.example.ordersystem.customer;

import com.example.ordersystem.address.Address;
import org.springframework.stereotype.Component;
import com.example.ordersystem.common.BaseMapper;

import java.util.stream.Collectors;

@Component
public class CustomerMapper extends BaseMapper<CustomerDTO, Customer> {

    @Override
    public CustomerDTO modelToDTO(Customer model) {
        CustomerDTO dto = new CustomerDTO();
        dto.setId(model.getId());
        dto.setFirstName(model.getFirstName());
        dto.setLastName(model.getLastName());
        dto.setAddressIds(model.getAddresses().stream().map(Address::getId).collect(Collectors.toSet()));
        return dto;
    }

    @Override
    public Customer dtoToModel(CustomerDTO dto) {
        Customer model = new Customer();
        model.setFirstName(dto.getFirstName());
        model.setLastName(dto.getLastName());
        dto.getAddressIds().forEach(addressId -> {
            Address address = new Address();
            address.setId(addressId);
            model.getAddresses().add(address);
        });
        return model;
    }
}