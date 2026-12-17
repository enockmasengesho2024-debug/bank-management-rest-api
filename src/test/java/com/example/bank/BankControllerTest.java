package com.example.bank;

import com.example.bank.Entity.Bank;
import com.example.bank.Repository.BankRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


    @SpringBootTest
    @AutoConfigureMockMvc
    @ActiveProfiles("test")
    class BankControllerTest {

        @Autowired
        private MockMvc mockMvc;

        @Test
        void shouldGetAllBanks() throws Exception {
            mockMvc.perform(get("/banks"))
                    .andExpect(status().isOk());
        }

        @Autowired
        private BankRepository repository;

        @Test
        void shouldReturnBankNamesAsJson() throws Exception {

            Bank bank = new Bank();
            bank.setName("Chase Bank Test");

            repository.save(bank);

            mockMvc.perform(get("/banks"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$[*].name")
                            .value(hasItem("Chase Bank Test")));
        }
    }

