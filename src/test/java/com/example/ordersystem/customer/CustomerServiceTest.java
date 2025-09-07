package com.example.ordersystem.customer;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class CustomerServiceTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testCreateCustomer() throws Exception {
        CustomerDTO customerDTO = new CustomerDTO("Jan", "Due");

        ResultActions result = mockMvc.perform(post("/api/customers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(customerDTO)));

        result.andExpect(status().isCreated())
                .andExpect(jsonPath("$.firstName").value("Jan"))
                .andExpect(jsonPath("$.lastName").value("Due"));
    }

    @Test
    public void testGetAllCustomers() throws Exception {
        ResultActions result = mockMvc.perform(get("/api/customers"));

        result.andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.content[0].firstName").isString());
    }

    @Test
    public void testGetCustomerById() throws Exception {
        ResultActions result = mockMvc.perform(get("/api/customers/1"));

        result.andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").isString());
    }

    @Test
    public void testDeleteCustomer() throws Exception {
        ResultActions result = mockMvc.perform(delete("/api/customers/1"));

        result.andExpect(status().isOk())
                .andExpect(content().string("Successfully deleted"));
    }

    @Test
    public void testUpdateCustomer() throws Exception {
        CustomerDTO updatedCustomerDTO = new CustomerDTO("UpdatedFirstName", "UpdatedLastName");

        ResultActions result = mockMvc.perform(put("/api/customers/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatedCustomerDTO)));

        result.andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("UpdatedFirstName"))
                .andExpect(jsonPath("$.lastName").value("UpdatedLastName"));
    }
}