package com.atm.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "atm")
public class ATM {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer atmId;
    
    @Column(nullable = false, length = 100)
    private String location;
    
    @Column(name = "cash_reserve", precision = 12, scale = 2)
    private BigDecimal cashReserve = BigDecimal.ZERO;
    
    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private ATMStatus status = ATMStatus.ACTIVE;
    
    @Column(name = "last_updated")
    private LocalDateTime lastUpdated = LocalDateTime.now();
    
    public enum ATMStatus {
        ACTIVE, MAINTENANCE
    }
    
    // Constructors
    public ATM() {}
    
    public ATM(String location, BigDecimal cashReserve, ATMStatus status) {
        this.location = location;
        this.cashReserve = cashReserve;
        this.status = status;
        this.lastUpdated = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Integer getAtmId() { return atmId; }
    public void setAtmId(Integer atmId) { this.atmId = atmId; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public BigDecimal getCashReserve() { return cashReserve; }
    public void setCashReserve(BigDecimal cashReserve) { this.cashReserve = cashReserve; }
    
    public ATMStatus getStatus() { return status; }
    public void setStatus(ATMStatus status) { this.status = status; }
    
    public LocalDateTime getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(LocalDateTime lastUpdated) { this.lastUpdated = lastUpdated; }
}