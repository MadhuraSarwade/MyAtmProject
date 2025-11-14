package com.atm.repository;

import com.atm.entity.CashInventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CashInventoryRepository extends JpaRepository<CashInventory,Integer> {
    List<CashInventory> findByAtm_AtmId(Integer atmId);
    Optional<CashInventory> findByAtm_AtmIdAndDenomination(Integer atmId, Integer denomination);
    
    @Query("SELECT SUM(ci.denomination * ci.quantity) FROM CashInventory ci WHERE ci.atm.atmId = :atmId")
    Optional<Double> getTotalCashByAtm(@Param("atmId") Integer atmId);
}