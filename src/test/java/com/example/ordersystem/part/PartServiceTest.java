package com.example.ordersystem.part;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.webjars.NotFoundException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
public class PartServiceTest {

    @Autowired
    private PartService partService;

    @MockBean
    private PartRepo partRepo;

    @MockBean
    private PartMapper partMapper;

    @Test
    public void testCreatePart() {
        PartDTO inputDTO = new PartDTO("TestPart");
        Part part = new Part();
        when(partMapper.dtoToModel(inputDTO)).thenReturn(part);
        when(partRepo.save(part)).thenReturn(part);
        when(partMapper.modelToDTO(part)).thenReturn(inputDTO);

        PartDTO result = partService.createPart(inputDTO);

        assertEquals(inputDTO, result);

        verify(partMapper, times(1)).dtoToModel(inputDTO);
        verify(partRepo, times(1)).save(part);
        verify(partMapper, times(1)).modelToDTO(part);
    }


    @Test
    public void testGetPartById() {
        long partId = 1L;
        Part part = new Part();
        PartDTO partDTO = new PartDTO("TestPart");
        when(partRepo.findByIdAndDeletedFalse(partId)).thenReturn(part);
        when(partMapper.modelToDTO(part)).thenReturn(partDTO);

        PartDTO result = partService.getPartById(partId);

        assertEquals(partDTO, result);

        verify(partRepo, times(1)).findByIdAndDeletedFalse(partId);
        verify(partMapper, times(1)).modelToDTO(part);
    }

    @Test
    public void testGetPartByIdNotFound() {
        long nonExistentPartId = 2L;
        when(partRepo.findByIdAndDeletedFalse(nonExistentPartId)).thenReturn(null);

        assertThrows(NotFoundException.class, () -> partService.getPartById(nonExistentPartId));

        verify(partRepo, times(1)).findByIdAndDeletedFalse(nonExistentPartId);
        verify(partMapper, never()).modelToDTO(any());
    }

    @Test
    public void testDeletePart() {
        long partId = 1L;
        Part part = new Part();
        when(partRepo.findById(partId)).thenReturn(part);

        partService.deletePart(partId);

        assertTrue(part.isDeleted());

        verify(partRepo, times(1)).findById(partId);
        verify(partRepo, times(1)).save(part);
    }

    @Test
    public void testDeletePartNotFound() {
        long nonExistentPartId = 2L;
        when(partRepo.findById(nonExistentPartId)).thenReturn(null);

        assertThrows(NotFoundException.class, () -> partService.deletePart(nonExistentPartId));

        verify(partRepo, times(1)).findById(nonExistentPartId);
        verify(partRepo, never()).save(any());
    }
}