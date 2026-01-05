package com.springboot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.model.BankModel;
import com.springboot.repository.BankRepository;

@Service
public class BankService {

    @Autowired
    private BankRepository repository;

    // Create Account
    public BankModel createAccount(BankModel bank) {
        bank.setStatus("ACTIVE");
        return repository.save(bank);
    }

    // Deposit Money
    public BankModel deposit(Long id, double amount) {
        BankModel bank = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        bank.setBalance(bank.getBalance() + amount);
        return repository.save(bank);
    }

    // Withdraw Money
    public BankModel withdraw(Long id, double amount) {
        BankModel bank = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (bank.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        bank.setBalance(bank.getBalance() - amount);
        return repository.save(bank);
    }

    // Balance Inquiry
    public double getBalance(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"))
                .getBalance();
    }
}
