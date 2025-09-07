package com.example.ordersystem.part;

import org.springframework.stereotype.Component;
import com.example.ordersystem.common.BaseMapper;

@Component
public class PartMapper extends BaseMapper<PartDTO, Part> {
    
    @Override
    public PartDTO modelToDTO(Part model) {
        PartDTO dto = new PartDTO();
        dto.setId(model.getId());
        dto.setName(model.getName());
        return dto;
    }

    @Override
    public Part dtoToModel(PartDTO dto) {
        Part model = new Part();
        model.setName(dto.getName());
        return model;
    }
}