package com.example.ordersystem.customer;

import com.example.ordersystem.common.BaseComponent;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.webjars.NotFoundException;

import java.util.Optional;

@Service
public class CustomerService extends BaseComponent {

    private final CustomerRepo customerRepo;
    private final CustomerMapper customerMapper;

    public CustomerService(CustomerRepo customerRepo, CustomerMapper customerMapper) {
        this.customerRepo = customerRepo;
        this.customerMapper = customerMapper;
    }

    public Page<CustomerDTO> getAllCustomers(Pageable pageable) {
        Page<Customer> customers = customerRepo.findAllByDeletedFalse(pageable);
        return customers.map(customerMapper::modelToDTO);
    }

    public CustomerDTO getCustomerById(long id) {
        Customer customer = customerRepo.findByIdAndDeletedFalse(id);

        if (customer == null) {
            throw new NotFoundException(String.format(CUSTOMER_NOT_FOUND_ERROR, id));
        }

        return customerMapper.modelToDTO(customer);
    }
    public CustomerDTO getCustomerByIdOld(long id) {
        Customer customer = customerRepo.findById(id);

        if (customer == null) {
            throw new NotFoundException(String.format(CUSTOMER_NOT_FOUND_ERROR, id));
        }

        return customerMapper.modelToDTO(customer);
    }

    public CustomerDTO createCustomer(CustomerDTO dto) {
        Customer customer = customerMapper.dtoToModel(dto);
        return customerMapper.modelToDTO(customerRepo.save(customer));
    }

    public void deleteCustomer(long id) {
        Customer customer = customerRepo.findById(id);

        if (customer != null) {
            if (customer.isDeleted()) {
                throw new RuntimeException(String.format(CUSTOMER_DELETION_EXCEPTION, id));
            }
            customer.setDeleted(true);
            customerRepo.save(customer);
        } else {
            throw new NotFoundException(String.format(CUSTOMER_NOT_FOUND_ERROR, id));
        }
    }

    public CustomerDTO updateCustomer(Long id, CustomerDTO dto) {
        Optional<Customer> customerOptional = customerRepo.findById(id);

        if (customerOptional.isPresent()) {
            Customer customer = customerOptional.get();
            if (customer.isDeleted()) {
                throw new NotFoundException(String.format(CUSTOMER_NOT_FOUND_ERROR, id));
            }
            customer.setFirstName(dto.getFirstName());
            customer.setLastName(dto.getLastName());
            customerRepo.save(customer);
            return customerMapper.modelToDTO(customer);
        } else {
            throw new NotFoundException(String.format(CUSTOMER_NOT_FOUND_ERROR, id));
        }
    }
}