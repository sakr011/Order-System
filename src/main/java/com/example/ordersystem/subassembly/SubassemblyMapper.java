package com.example.ordersystem.subassembly;

import org.springframework.stereotype.Component;
import com.example.ordersystem.common.BaseMapper;

@Component
public class SubassemblyMapper extends BaseMapper<SubassemblyDTO, Subassembly> {
    
    @Override
    public SubassemblyDTO modelToDTO(Subassembly model) {
        SubassemblyDTO dto = new SubassemblyDTO();
        dto.setId(model.getId());
        dto.setName(model.getName());
        dto.setParts(model.getParts());
        return dto;
    }

    @Override
    public Subassembly dtoToModel(SubassemblyDTO dto) {
        Subassembly model = new Subassembly();
        model.setName(dto.getName());
        model.setParts(dto.getParts());
        return model;
    }
}
