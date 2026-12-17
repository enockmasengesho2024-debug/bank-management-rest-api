package com.example.bank.Controller;

import com.example.bank.dto.BankRequest;
import com.example.bank.Entity.Bank;
import com.example.bank.Service.BankService;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;

@RestController

@RequestMapping("/banks")

public class BankController {

    private BankService service;

    public BankController(BankService service) {
        this.service = service;
    }

    @GetMapping
    public List<Bank> getAllBanks() {
        return service.getAllBanks();
    }

    @GetMapping("/{id}")
    public Bank getBankById(@PathVariable Long id) {
        return service.getBank(id);
    }


    @GetMapping("/{id}/accounts/count")
    public int getAccountsCount(@PathVariable Long id) {
        return service.getAccountCount(id);
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Bank createBank(
            @Valid @RequestBody BankRequest request) {

        return service.createBank(request);
    }
    @PutMapping("/{id}")
    public Bank updateBank(@PathVariable Long id, @RequestBody Bank bank) {
        return service.updateBank(id, bank);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBank(@PathVariable Long id) {
         service.deleteBank(id);
    }

}
