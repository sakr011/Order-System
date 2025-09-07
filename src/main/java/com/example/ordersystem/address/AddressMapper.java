package com.example.ordersystem.address;

import com.example.ordersystem.customer.Customer;
import org.springframework.stereotype.Component;
import com.example.ordersystem.common.BaseMapper;

import java.util.stream.Collectors;

@Component
public class AddressMapper extends BaseMapper<AddressDTO, Address> {

    @Override
    public AddressDTO modelToDTO(Address model) {
        AddressDTO dto = new AddressDTO();
        dto.setId(model.getId());
        dto.setStreet(model.getStreet());
        dto.setCustomerIds(model.getCustomers().stream().map(Customer::getId).collect(Collectors.toSet()));
        return dto;
    }
                        
    @Override
    public Address dtoToModel(AddressDTO dto) {
        Address model = new Address();
        model.setStreet(dto.getStreet());
        dto.getCustomerIds().forEach(customerId -> {
            Customer customer = new Customer();
            customer.setId(customerId);
            model.getCustomers().add(customer);
        });
        return model;
    }
}
