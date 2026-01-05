package  com.springboot.model;

import jakarta.persistence.*;

@Entity
@Table(name = "bank_account1")
public class BankModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100)
    private String name;

    private double balance;

    @Column(length = 50)
    private String status;

    public BankModel() {}

    public BankModel(String name, double balance, String status) {
        this.name = name;
        this.balance = balance;
        this.status = status;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
