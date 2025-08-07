package com.hb.spring.tricount.controller;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.hb.spring.tricount.business.CustomUserDetailsService;
import com.hb.spring.tricount.business.ExpenseService;
import com.hb.spring.tricount.configuration.JwtUtils;
import com.hb.spring.tricount.dto.expense.ExpenseCreateDTO;
import com.hb.spring.tricount.dto.expense.ExpenseResponseDTO;
import com.hb.spring.tricount.entity.ExpenseCategory;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ExpenseController.class)
@AutoConfigureMockMvc(addFilters = false)
class ExpenseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ExpenseService expenseService;

    @MockBean
    private CustomUserDetailsService customUserDetailsService;

    @MockBean
    private JwtUtils jwtUtils;


    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldCreateExpense() throws Exception {
        Long groupId = 1L;
        ExpenseCreateDTO dto = new ExpenseCreateDTO( "Déjeuner entre amis",
                30.5,
                ExpenseCategory.RESTAURANT_BAR,
                2L);
        ExpenseResponseDTO response = new ExpenseResponseDTO( 1L,
                "Déjeuner entre amis",
                30.5,
                LocalDate.now(),
                "Alice",
                1L,
                "FOOD"                );

        Mockito.when(expenseService.createExpense(Mockito.any(), Mockito.eq(groupId)))
                .thenReturn(response);

        mockMvc.perform(post("/api/groups/{groupId}/expenses", groupId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated());
    }
}

