package com.atm.repository;

import com.atm.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByAccountNumber(String accountNumber);
    
    @Query("SELECT a FROM Account a WHERE a.accountNumber = :accountNumber AND a.pin = :pin")
    Optional<Account> findByAccountNumberAndPin(@Param("accountNumber") String accountNumber, 
                                               @Param("pin") String pin);
    
    @Query("SELECT a.balance FROM Account a WHERE a.accountNumber = :accountNumber")
    Optional<Double> findBalanceByAccountNumber(@Param("accountNumber") String accountNumber);
    
    List<Account> findByUser_UserId(Long userId);
    
    @Query("SELECT COUNT(a) > 0 FROM Account a WHERE a.accountNumber = :accountNumber")
    boolean existsByAccountNumber(@Param("accountNumber") String accountNumber);
}