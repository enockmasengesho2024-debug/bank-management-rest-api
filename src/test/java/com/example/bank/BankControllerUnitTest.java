package com.example.bank;

import com.example.bank.Controller.BankController;
import com.example.bank.Entity.Bank;
import com.example.bank.Service.BankService;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class BankControllerUnitTest {

    @Test
    void shouldReturnBanks() throws Exception {

        // Mockito: Fake Service
        BankService service = mock(BankService.class);

        Bank bank = new Bank();
        bank.setName("Chase Bank");

        when(service.getAllBanks())
                .thenReturn(List.of(bank));

        // MockMvc: Test the real Controller
        MockMvc mockMvc = MockMvcBuilders
                .standaloneSetup(new BankController(service))
                .build();

        mockMvc.perform(get("/banks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name")
                        .value("Chase Bank"));

        // Mockito: Verify method call
        verify(service).getAllBanks();
    }
}
