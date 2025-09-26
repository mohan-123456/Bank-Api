package com.example.bankapi.service;

import com.example.bankapi.model.BankAccount;
import com.example.bankapi.repository.BankAccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BankAccountService {
    private final BankAccountRepository repo;

    public BankAccountService(BankAccountRepository repo) {
        this.repo = repo;
    }

    public List<BankAccount> getAllAccounts() {
        return repo.findAll();
    }

    public BankAccount getAccountById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public BankAccount createAccount(BankAccount account) {
        return repo.save(account);
    }

    public BankAccount updateAccount(Long id, BankAccount account) {
        BankAccount existing = repo.findById(id).orElse(null);
        if (existing != null) {
            existing.setAccountNumber(account.getAccountNumber());
            existing.setAccountHolder(account.getAccountHolder());
            existing.setBalance(account.getBalance());
            return repo.save(existing);
        }
        return null;
    }

    public void deleteAccount(Long id) {
        repo.deleteById(id);
    }
}
