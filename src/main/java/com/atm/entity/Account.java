package com.atm.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "accounts")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer accountId;  // Change from Long to Integer
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Column(name = "account_number", unique = true, nullable = false, length = 20)
    private String accountNumber;
    
    @Column(nullable = false, length = 64)
    private String pin;
    
    @Column(name = "account_type", nullable = false, length = 20)
    private String accountType;
    
    @Column(precision = 12, scale = 2)
    private BigDecimal balance = BigDecimal.ZERO;
    
    // Constructors, Getters and Setters
    public Account() {}
    
    public Account(User user, String accountNumber, String pin, String accountType, BigDecimal balance) {
        this.user = user;
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.accountType = accountType;
        this.balance = balance;
    }
    
    public Integer getAccountId() { return accountId; }
    public void setAccountId(Integer accountId) { this.accountId = accountId; }
    
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    
    public String getPin() { return pin; }
    public void setPin(String pin) { this.pin = pin; }
    
    public String getAccountType() { return accountType; }
    public void setAccountType(String accountType) { this.accountType = accountType; }
    
    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }
}