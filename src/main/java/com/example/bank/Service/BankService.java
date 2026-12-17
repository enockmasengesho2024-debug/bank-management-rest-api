package com.example.bank.Service;

import com.example.bank.dto.BankRequest;
import com.example.bank.Entity.Bank;
import com.example.bank.Repository.BankRepository;
import com.example.bank.dto.BankRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class BankService {

    @Transactional(readOnly = true)
    public int getAccountCount(Long bankId) {
        Bank bank = getBank(bankId);
        return bank.getAccounts().size();
    }

    private final BankRepository repository;
    public BankService(BankRepository repository)
    {
        this.repository = repository;
    }

    public List<Bank> getAllBanks(){
        return repository.findAll();
    }

    public Bank getBank(Long id){
        return repository.findById(id)
                .orElseThrow(()->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "bank not found"
                        )
                );
    }

    public Bank createBank(BankRequest request){
        Bank bank = new Bank();
        bank.setName(request.name());
        bank.setEmail(request.email());

        return repository.save(bank);
    }

    public Bank updateBank(Long id, Bank bank){
        Bank existing = getBank(id);

        existing.setName(bank.getName());
        return repository.save(existing);
    }

    public void deleteBank(Long id){
        Bank existing = getBank(id);

        repository.delete(existing);
    }


}
