package com.atm.repository;

import com.atm.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Integer> {
    List<Transaction> findByAccount_AccountNumberOrderByTimestampDesc(String accountNumber);
    
    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.account.accountNumber = :accountNumber AND t.transactionType = 'WITHDRAWAL' AND FUNCTION('DATE', t.timestamp) = CURRENT_DATE")
    Optional<Double> getTodayWithdrawalTotal(@Param("accountNumber") String accountNumber);
    
    @Query("SELECT t FROM Transaction t WHERE t.account.accountNumber = :accountNumber AND t.timestamp BETWEEN :startDate AND :endDate ORDER BY t.timestamp DESC")
    List<Transaction> findByAccountAndDateRange(@Param("accountNumber") String accountNumber,
                                               @Param("startDate") LocalDateTime startDate,
                                               @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT COUNT(t) FROM Transaction t WHERE t.account.accountNumber = :accountNumber AND t.transactionType = 'WITHDRAWAL' AND t.timestamp >= :timestamp")
    Long countWithdrawalsSince(@Param("accountNumber") String accountNumber, 
                              @Param("timestamp") LocalDateTime timestamp);
}