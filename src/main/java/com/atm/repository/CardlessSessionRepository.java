package com.atm.repository;

import com.atm.entity.CardlessSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface CardlessSessionRepository extends JpaRepository<CardlessSession, Integer> {
    Optional<CardlessSession> findByOtpAndIsUsedFalse(String otp);
    
    @Query("SELECT cs FROM CardlessSession cs WHERE cs.otp = :otp AND cs.expiryTimestamp > :now AND cs.isUsed = false")
    Optional<CardlessSession> findValidSession(@Param("otp") String otp, @Param("now") LocalDateTime now);
    
    List<CardlessSession> findByUser_UserIdAndIsUsedFalse(Integer userId);
}