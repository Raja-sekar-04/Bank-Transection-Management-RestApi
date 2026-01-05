package  com.springboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.springboot.model.BankModel;
import com.springboot.service.BankService;

@RestController
@RequestMapping("/bank")
public class BankController {

    @Autowired
    private BankService service;

    // Create Account
    @PostMapping("/create")
    public BankModel createAccount(@RequestBody BankModel bank) {
        return service.createAccount(bank);
    }

    // Deposit
    @PutMapping("/deposit/{id}/{amount}")
    public BankModel deposit(@PathVariable Long id,
                             @PathVariable double amount) {
        return service.deposit(id, amount);
    }

    // Withdraw
    @PutMapping("/withdraw/{id}/{amount}")
    public BankModel withdraw(@PathVariable Long id,
                              @PathVariable double amount) {
        return service.withdraw(id, amount);
    }

    // Balance Inquiry
    @GetMapping("/balance/{id}")
    public double balance(@PathVariable Long id) {
        return service.getBalance(id);
    }
}
