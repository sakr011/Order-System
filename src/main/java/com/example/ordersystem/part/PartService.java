package com.example.ordersystem.part;

import org.webjars.NotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.example.ordersystem.common.BaseComponent;

import java.util.Optional;

@Service
public class PartService extends BaseComponent {

    private final PartRepo partRepo;
    private final PartMapper partMapper;

    public PartService(PartRepo partRepo, PartMapper partMapper) {
        this.partRepo = partRepo;
        this.partMapper = partMapper;
    }

    public Page<PartDTO> getAllParts(Pageable pageable) {
        Page<Part> parts = partRepo.findAllByDeletedFalse(pageable);
        return parts.map(partMapper::modelToDTO);
    }

    public PartDTO getPartById(long id) {
        Part part = partRepo.findByIdAndDeletedFalse(id);

        if (part == null) {
            throw new NotFoundException(String.format(PART_NOT_FOUND_ERROR, id));
        }

        return partMapper.modelToDTO(part);
    }

    public PartDTO createPart(PartDTO dto) {
        Part part = partMapper.dtoToModel(dto);
        return partMapper.modelToDTO(partRepo.save(part));
    }

    public void deletePart(long id) {
        Part part = partRepo.findById(id);

        if (part != null) {
            if (part.isDeleted()) {
                throw new RuntimeException(String.format(PART_DELETION_EXCEPTION, id));
            }
            part.setDeleted(true);
            partRepo.save(part);
        } else {
            throw new NotFoundException(String.format(PART_NOT_FOUND_ERROR, id));
        }
    }

    public PartDTO updatePart(Long id, PartDTO dto) {
        Optional<Part> partOptional = partRepo.findById(id);

        if (partOptional.isPresent()) {
            Part part = partOptional.get();
            if (part.isDeleted()) {
                throw new NotFoundException(String.format(PART_NOT_FOUND_ERROR, id));
            }
            part.setName(dto.getName());
            partRepo.save(part);
            return partMapper.modelToDTO(part);
        } else {
            throw new NotFoundException(String.format(PART_NOT_FOUND_ERROR, id));
        }
    }
}