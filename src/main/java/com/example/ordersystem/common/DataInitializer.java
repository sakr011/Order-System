package com.example.ordersystem.common;

import com.example.ordersystem.address.AddressDTO;
import com.example.ordersystem.address.AddressMapper;
import com.example.ordersystem.address.AddressRepo;
import com.example.ordersystem.customer.CustomerDTO;
import com.example.ordersystem.customer.CustomerMapper;
import com.example.ordersystem.customer.CustomerRepo;
import com.example.ordersystem.machine.MachineDTO;
import com.example.ordersystem.machine.MachineMapper;
import com.example.ordersystem.machine.MachineRepo;
import com.example.ordersystem.part.PartDTO;
import com.example.ordersystem.part.PartMapper;
import com.example.ordersystem.part.PartRepo;
import com.example.ordersystem.subassembly.SubassemblyDTO;
import com.example.ordersystem.subassembly.SubassemblyMapper;
import com.example.ordersystem.subassembly.SubassemblyRepo;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {

    private final CustomerRepo customerRepo;
    private final CustomerMapper customerMapper;
    private final AddressRepo addressRepo;
    private final AddressMapper addressMapper;
    private final PartRepo partRepo;
    private final PartMapper partMapper;
    private final SubassemblyRepo subassemblyRepo;
    private final SubassemblyMapper subassemblyMapper;
    private final MachineRepo machineRepo;
    private final MachineMapper machineMapper;

    public DataInitializer(CustomerRepo customerRepo, CustomerMapper customerMapper, AddressRepo addressRepo,
                           AddressMapper addressMapper, PartRepo partRepo, PartMapper partMapper,
                           SubassemblyRepo subassemblyRepo, SubassemblyMapper subassemblyMapper,
                           MachineRepo machineRepo, MachineMapper machineMapper) {
        this.customerRepo = customerRepo;
        this.customerMapper = customerMapper;
        this.addressRepo = addressRepo;
        this.addressMapper = addressMapper;
        this.partRepo = partRepo;
        this.partMapper = partMapper;
        this.subassemblyRepo = subassemblyRepo;
        this.subassemblyMapper = subassemblyMapper;
        this.machineRepo = machineRepo;
        this.machineMapper = machineMapper;
    }
    @PostConstruct
    public void initCustomers() {
        customerRepo.save(customerMapper.dtoToModel(new CustomerDTO("Jeroen", "V")));
        customerRepo.save(customerMapper.dtoToModel(new CustomerDTO("Kjell", "Petter")));
    }

    @PostConstruct
    public void initAddresses() {
        addressRepo.save(addressMapper.dtoToModel(new AddressDTO("Bigmanstreet")));
        addressRepo.save(addressMapper.dtoToModel(new AddressDTO("Smallmanstreet")));
    }

    @PostConstruct
    public void initParts() {
        partRepo.save(partMapper.dtoToModel(new PartDTO("FlatheadScrew")));
        partRepo.save(partMapper.dtoToModel(new PartDTO("Wood")));
    }

    @PostConstruct
    public void initSubassemblies() {
        subassemblyRepo.save(subassemblyMapper.dtoToModel(new SubassemblyDTO("Planks")));
        subassemblyRepo.save(subassemblyMapper.dtoToModel(new SubassemblyDTO("DeathBat")));
    }

    @PostConstruct
    public void initMachines() {
        machineRepo.save(machineMapper.dtoToModel(new MachineDTO("MovingFloor")));
        machineRepo.save(machineMapper.dtoToModel(new MachineDTO("DeathMachine")));
    }

}
