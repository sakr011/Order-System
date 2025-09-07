package com.example.ordersystem.machine;

import com.example.ordersystem.common.BaseComponent;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.webjars.NotFoundException;

import java.util.Optional;

@Service
public class MachineService extends BaseComponent {
    private final MachineRepo machineRepo;
    private final MachineMapper machineMapper;

    public MachineService(MachineRepo machineRepo, MachineMapper machineMapper) {
        this.machineRepo = machineRepo;
        this.machineMapper = machineMapper;
    }

    public Page<MachineDTO> getAllMachines(Pageable pageable) {
        Page<Machine> machines = machineRepo.findAllByDeletedFalse(pageable);
        return machines.map(machineMapper::modelToDTO);
    }

    public MachineDTO getMachineById(long id) {
        Machine machine = machineRepo.findByIdAndDeletedFalse(id);

        if (machine == null) {
            throw new NotFoundException(String.format(MACHINE_NOT_FOUND_ERROR, id));
        }

        return machineMapper.modelToDTO(machine);
    }
    public MachineDTO getMachineByIdOld(long id) {
        Machine machine = machineRepo.findById(id);

        if (machine == null) {
            throw new NotFoundException(String.format(MACHINE_NOT_FOUND_ERROR, id));
        }

        return machineMapper.modelToDTO(machine);
    }

    public MachineDTO createMachine(MachineDTO dto) {
        Machine machine = machineRepo.save(machineMapper.dtoToModel(dto));
        return machineMapper.modelToDTO(machine);
    }

    public void deleteMachine(long id)  {
        Machine machine = machineRepo.findById(id);

        if (machine != null) {
            if (machine.isDeleted()) {
                throw new RuntimeException(String.format(MACHINE_DELETION_EXCEPTION, id));
            }
            machine.setDeleted(true);
            machineRepo.save(machine);
        } else {
            throw new NotFoundException(String.format(MACHINE_NOT_FOUND_ERROR, id));
        }
    }

    public MachineDTO updateMachine(Long id, MachineDTO dto) {
        Optional<Machine> machineOptional = machineRepo.findById(id);

        if (machineOptional.isPresent()) {
            Machine machine = machineOptional.get();
            if (machine.isDeleted()) {
                throw new NotFoundException(String.format(MACHINE_NOT_FOUND_ERROR, id));
            }
            machine.setName(dto.getName());
            machineRepo.save(machine);
            return machineMapper.modelToDTO(machine);
        } else {
            throw new NotFoundException(String.format(MACHINE_NOT_FOUND_ERROR, id));
        }
    }
}