package com.example.ordersystem.machine;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import java.util.ArrayList;
import java.util.List;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
class MachineServiceTest {
    @InjectMocks
    private MachineController machineController;

    @Mock
    private MachineService machineService;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @BeforeEach
    public void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(machineController).build();
        objectMapper = new ObjectMapper();
    }

    public MachineDTO createMachine() {
        MachineDTO machine = new MachineDTO();
        machine.setId(1L);
        machine.setName("Machine 1");
        return machine;
    }

    public List<MachineDTO> createMachines() {
        List<MachineDTO> machineList = new ArrayList<>();
        MachineDTO machine1 = new MachineDTO();
        machine1.setId(1L);
        machine1.setName("Machine 1");
        machineList.add(machine1);

        MachineDTO machine2 = new MachineDTO();
        machine2.setId(2L);
        machine2.setName("Machine 2");
        machineList.add(machine2);

        return machineList;
    }

    @Test
    public void createMachineTest() throws Exception {
        MachineDTO machine = createMachine();
        when(machineService.createMachine(Mockito.any(MachineDTO.class))).thenReturn(machine);

        mockMvc.perform(MockMvcRequestBuilders.post("/api/machines")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(machine)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(machine.getId()))
                .andExpect(MockMvcResultMatchers.jsonPath("$.name").value(machine.getName()));

        verify(machineService, times(1)).createMachine(Mockito.any(MachineDTO.class));
    }

    @Test
    public void getMachineByIdTest() throws Exception {
        MachineDTO machine = createMachine();
        when(machineService.getMachineById(Mockito.anyLong())).thenReturn(machine);

        mockMvc.perform(MockMvcRequestBuilders.get("/api/machines/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(machine)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(machine.getId()))
                .andExpect(MockMvcResultMatchers.jsonPath("$.name").value(machine.getName()));

        verify(machineService, times(1)).getMachineById(Mockito.anyLong());
    }

    @Test
    public void updateMachineTest() throws Exception {
        MachineDTO machine = createMachine();
        when(machineService.updateMachine(Mockito.anyLong(), Mockito.any(MachineDTO.class))).thenReturn(machine);

        mockMvc.perform(put("/api/machines/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(machine)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(machine.getId()))
                .andExpect(MockMvcResultMatchers.jsonPath("$.name").value(machine.getName()));

        verify(machineService, times(1)).updateMachine(Mockito.anyLong(), Mockito.any(MachineDTO.class));
    }
}
