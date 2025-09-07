package com.example.ordersystem.address;

import com.example.ordersystem.common.BaseComponent;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.webjars.NotFoundException;

import java.util.Optional;

@Service
public class AddressService extends BaseComponent {

    private final AddressRepo addressRepo;
    private final AddressMapper addressMapper;

    public AddressService(AddressRepo addressRepo, AddressMapper addressMapper) {
        this.addressRepo = addressRepo;
        this.addressMapper = new AddressMapper();
    }

    public Page<AddressDTO> getAllAddresses(Pageable pageable) {
        Page<Address> addresses = addressRepo.findAllByDeletedFalse(pageable);
        return addresses.map(addressMapper::modelToDTO);
    }

    public AddressDTO getAddressById(long id) {
        Address address = addressRepo.findByIdAndDeletedFalse(id);

        if (address == null) {
            throw new NotFoundException(String.format(ADDRESS_NOT_FOUND_ERROR, id));
        }

        return addressMapper.modelToDTO(address);
    }

    public AddressDTO getAddressByIdOld(long id) {
        Address address = addressRepo.findById(id);

        if (address == null) {
            throw new NotFoundException(String.format(ADDRESS_NOT_FOUND_ERROR, id));
        }

        return addressMapper.modelToDTO(address);
    }

    public AddressDTO createAddress(AddressDTO dto) {
        Address address = addressMapper.dtoToModel(dto);
        return addressMapper.modelToDTO(addressRepo.save(address));
    }

    public void deleteAddress(long id) {
        Address address = addressRepo.findById(id);

        if (address != null) {
            if (address.isDeleted()) {
                throw new RuntimeException(String.format(ADDRESS_DELETION_EXCEPTION, id));
            }
            address.setDeleted(true);
            addressRepo.save(address);
        } else {
            throw new NotFoundException(String.format(ADDRESS_NOT_FOUND_ERROR, id));
        }
    }

    public AddressDTO updateAddress(Long id, AddressDTO dto) {
        Optional<Address> addressOptional = addressRepo.findById(id);

        if (addressOptional.isPresent()) {
            Address address = addressOptional.get();
            if (address.isDeleted()) {
                throw new NotFoundException(String.format(ADDRESS_NOT_FOUND_ERROR, id));
            }

            address.setStreet(dto.getStreet());
            addressRepo.save(address);
            return addressMapper.modelToDTO(address);
        } else {
            throw new NotFoundException(String.format(ADDRESS_NOT_FOUND_ERROR, id));
        }
    }
}