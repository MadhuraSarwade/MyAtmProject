package com.atm.repository;

import com.atm.entity.ATM;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ATMRepository extends JpaRepository<ATM, Integer> {
    List<ATM> findByStatus(ATM.ATMStatus status);
    Optional<ATM> findByLocation(String location);
    
    @Query("SELECT SUM(c.denomination * c.quantity) FROM CashInventory c WHERE c.atm.atmId = :atmId")
    Optional<Double> getTotalCashAvailable(@Param("atmId") Integer atmId);
}