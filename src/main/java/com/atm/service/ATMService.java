package com.atm.service;

import com.atm.entity.*;
import com.atm.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Service
@Transactional
public class ATMService {

    @Autowired private AccountRepository accountRepository;
    @Autowired private ATMRepository atmRepository;
    @Autowired private TransactionRepository transactionRepository;

    // ========== WORKING WITHDRAWAL METHOD ==========

    public Map<String, Object> withdraw(String accountNumber, BigDecimal amount, Integer atmId) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            System.out.println("=== WITHDRAWAL REQUEST ===");
            System.out.println("Account: " + accountNumber + ", Amount: ₹" + amount);

            // Basic validation
            if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
                response.put("success", false);
                response.put("error", "Withdrawal amount must be positive");
                return response;
            }

            // Check if amount is in multiples of ₹100
            if (amount.remainder(new BigDecimal("100")).compareTo(BigDecimal.ZERO) != 0) {
                response.put("success", false);
                response.put("error", "Amount must be in multiples of ₹100");
                return response;
            }

            // Find account
            Optional<Account> accountOpt = accountRepository.findByAccountNumber(accountNumber);
            if (!accountOpt.isPresent()) {
                response.put("success", false);
                response.put("error", "Account not found");
                return response;
            }

            Account account = accountOpt.get();
            System.out.println("Account balance: ₹" + account.getBalance());

            // Check sufficient balance
            if (account.getBalance().compareTo(amount) < 0) {
                response.put("success", false);
                response.put("error", "Insufficient balance. Available: ₹" + account.getBalance());
                return response;
            }

            // Check ATM exists
            Optional<ATM> atmOpt = atmRepository.findById(atmId);
            if (!atmOpt.isPresent()) {
                response.put("success", false);
                response.put("error", "ATM not found");
                return response;
            }

            // UPDATE BALANCE - Simple approach
            BigDecimal newBalance = account.getBalance().subtract(amount);
            account.setBalance(newBalance);
            accountRepository.save(account);
            System.out.println("New balance: ₹" + newBalance);

            // CREATE TRANSACTION - Safe approach
            try {
                Transaction transaction = new Transaction();
                transaction.setAccount(account);
                transaction.setTransactionType("WITHDRAWAL");
                transaction.setAmount(amount);
                transaction.setTimestamp(LocalDateTime.now());
                transactionRepository.save(transaction);
                System.out.println("Transaction recorded");
            } catch (Exception e) {
                System.out.println("⚠️ Transaction logging failed, but withdrawal completed: " + e.getMessage());
                // Continue even if transaction logging fails
            }

            response.put("success", true);
            response.put("newBalance", newBalance);
            response.put("message", "Withdrawal successful! ₹" + amount + " withdrawn.");

            System.out.println("✅ WITHDRAWAL SUCCESSFUL");

        } catch (Exception e) {
            System.out.println("❌ WITHDRAWAL FAILED: " + e.getMessage());
            e.printStackTrace();
            response.put("success", false);
            response.put("error", "Transaction failed. Please try again.");
        }
        
        return response;
    }

    // ========== OTHER METHODS (Keep them as they are working) ==========

    public Account authenticate(String accountNumber, String pin) {
        try {
            Optional<Account> accountOpt = accountRepository.findByAccountNumber(accountNumber);
            
            if (!accountOpt.isPresent()) {
                throw new RuntimeException("Invalid account number");
            }

            Account account = accountOpt.get();
            if (!pin.equals(account.getPin())) {
                throw new RuntimeException("Invalid PIN");
            }

            return account;
        } catch (Exception e) {
            throw new RuntimeException("Authentication failed: " + e.getMessage());
        }
    }

    public Optional<Account> getAccount(String accountNumber) {
        try {
            return accountRepository.findByAccountNumber(accountNumber);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public BigDecimal checkBalance(String accountNumber) {
        try {
            Optional<Account> accountOpt = accountRepository.findByAccountNumber(accountNumber);
            if (!accountOpt.isPresent()) {
                throw new RuntimeException("Account not found");
            }
            return accountOpt.get().getBalance();
        } catch (Exception e) {
            throw new RuntimeException("Failed to check balance: " + e.getMessage());
        }
    }

    public Map<String, Object> deposit(String accountNumber, BigDecimal amount, Integer atmId) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
                response.put("success", false);
                response.put("error", "Deposit amount must be positive");
                return response;
            }

            Optional<Account> accountOpt = accountRepository.findByAccountNumber(accountNumber);
            if (!accountOpt.isPresent()) {
                response.put("success", false);
                response.put("error", "Account not found");
                return response;
            }

            Account account = accountOpt.get();

            // Update balance
            BigDecimal newBalance = account.getBalance().add(amount);
            account.setBalance(newBalance);
            accountRepository.save(account);

            // Create transaction
            Transaction transaction = new Transaction();
            transaction.setAccount(account);
            transaction.setTransactionType("DEPOSIT");
            transaction.setAmount(amount);
            transaction.setTimestamp(LocalDateTime.now());
            transactionRepository.save(transaction);

            response.put("success", true);
            response.put("newBalance", newBalance);
            response.put("message", "Deposit successful! ₹" + amount + " deposited.");

        } catch (Exception e) {
            response.put("success", false);
            response.put("error", "Deposit failed: " + e.getMessage());
        }
        
        return response;
    }

    public List<Transaction> getTransactionHistory(String accountNumber) {
        try {
            List<Transaction> transactions = transactionRepository.findByAccount_AccountNumberOrderByTimestampDesc(accountNumber);
            return transactions != null ? transactions : new ArrayList<>();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public List<ATM> getActiveATMs() {
        try {
            return atmRepository.findByStatus(ATM.ATMStatus.ACTIVE);
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}