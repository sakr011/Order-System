package com.example.ordersystem.machine;

import org.springframework.stereotype.Component;
import com.example.ordersystem.common.BaseMapper;

@Component
public class MachineMapper extends BaseMapper<MachineDTO, Machine> {
    
    @Override
    public MachineDTO modelToDTO(Machine model) {
        MachineDTO dto = new MachineDTO();
        dto.setId(model.getId());
        dto.setName(model.getName());
        dto.setSubassemblies(model.getSubassemblies());
        return dto;
    }

    @Override
    public Machine dtoToModel(MachineDTO dto) {
        Machine model = new Machine();
        model.setName(dto.getName());
        model.setSubassemblies(dto.getSubassemblies());
        return model;
    }
}
