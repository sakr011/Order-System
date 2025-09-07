package com.example.ordersystem.subassembly;

import com.example.ordersystem.common.BaseComponent;
import org.springframework.stereotype.Service;
import org.webjars.NotFoundException;
import java.util.Optional;

@Service
public class SubassemblyService extends BaseComponent {

    private final SubassemblyRepo subassemblyRepo;
    private final SubassemblyMapper subassemblyMapper;

    public SubassemblyService(SubassemblyRepo subassemblyRepo, SubassemblyMapper subassemblyMapper) {
        this.subassemblyRepo = subassemblyRepo;
        this.subassemblyMapper = subassemblyMapper;
    }

    public SubassemblyDTO getSubassemblyById(long id) {
        Subassembly subassembly = subassemblyRepo.findByIdAndDeletedFalse(id);

        if (subassembly == null) {
            throw new NotFoundException(String.format(SUBASSEMBLY_NOT_FOUND_ERROR, id));
        }

        return subassemblyMapper.modelToDTO(subassembly);
    }

    public SubassemblyDTO getSubassemblyByIdOld(long id) {
        Subassembly subassembly = subassemblyRepo.findById(id);

        if (subassembly == null) {
            throw new NotFoundException(String.format(SUBASSEMBLY_NOT_FOUND_ERROR, id));
        }

        return subassemblyMapper.modelToDTO(subassembly);
    }

    public SubassemblyDTO createSubassembly(SubassemblyDTO dto) {
        Subassembly subassembly = subassemblyMapper.dtoToModel(dto);
        return subassemblyMapper.modelToDTO(subassemblyRepo.save(subassembly));
    }

    public void deleteSubassembly(long id)  {
        Subassembly subassembly = subassemblyRepo.findById(id);

        if (subassembly != null) {
            if (subassembly.isDeleted()) {
                throw new RuntimeException(String.format(SUBASSEMBLY_DELETION_EXCEPTION, id));
            }
            subassembly.setDeleted(true);
            subassemblyRepo.save(subassembly);
        } else {
            throw new NotFoundException(String.format(SUBASSEMBLY_NOT_FOUND_ERROR, id));
        }
    }

    public SubassemblyDTO updateSubassembly(Long id, SubassemblyDTO dto) {
        Optional<Subassembly> subassemblyOptional = subassemblyRepo.findById(id);

        if (subassemblyOptional.isPresent()) {
            Subassembly subassembly = subassemblyOptional.get();
            if (subassembly.isDeleted()) {
                throw new NotFoundException(String.format(SUBASSEMBLY_NOT_FOUND_ERROR, id));
            }
            subassembly.setName(dto.getName());
            subassemblyRepo.save(subassembly);
            return subassemblyMapper.modelToDTO(subassembly);
        } else {
            throw new NotFoundException(String.format(SUBASSEMBLY_NOT_FOUND_ERROR, id));
        }
    }
}