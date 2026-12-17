package com.example.bank.Service;

import com.example.bank.Entity.Bank;
import com.example.bank.Repository.BankRepository;

import org.junit.jupiter.api.Test;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BankServiceTest {

    @Test
    void shouldReturnBankById() {

        BankRepository repository =
                mock(BankRepository.class);

        Bank bank = new Bank();
        bank.setId(5L);
        bank.setName("Chase Bank");

        when(repository.findById(5L))
                .thenReturn(Optional.of(bank));

        BankService service = new BankService(repository);

        Bank result = service.getBank(5L);

        assertEquals("Chase Bank", result.getName());
    }

    @Test
    void shouldThrowWhenBankNotFound() {

        BankRepository repository = mock(BankRepository.class);

        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        BankService service = new BankService(repository);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> service.getBank(99L)
        );

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());

        verify(repository).findById(99L);
    }

}