package com.atm.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "withdrawal_requests")
public class WithdrawalRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer requestId;
    
    @ManyToOne
    @JoinColumn(name = "session_id", nullable = false)
    private CardlessSession session;
    
    @ManyToOne
    @JoinColumn(name = "atm_id", nullable = false)
    private ATM atm;
    
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;
    
    @Column(name = "denomination_breakdown", columnDefinition = "JSON")
    private String denominationBreakdown;
    
    @Column(name = "request_status")
    private String requestStatus;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    // Constructors, Getters and Setters
    public WithdrawalRequest() {}
    
    public WithdrawalRequest(CardlessSession session, ATM atm, BigDecimal amount, String denominationBreakdown) {
        this.session = session;
        this.atm = atm;
        this.amount = amount;
        this.denominationBreakdown = denominationBreakdown;
        this.requestStatus = "Pending";
        this.createdAt = LocalDateTime.now();
    }
    
    public Integer getRequestId() { return requestId; }
    public void setRequestId(Integer requestId) { this.requestId = requestId; }
    
    public CardlessSession getSession() { return session; }
    public void setSession(CardlessSession session) { this.session = session; }
    
    public ATM getAtm() { return atm; }
    public void setAtm(ATM atm) { this.atm = atm; }
    
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    
    public String getDenominationBreakdown() { return denominationBreakdown; }
    public void setDenominationBreakdown(String denominationBreakdown) { this.denominationBreakdown = denominationBreakdown; }
    
    public String getRequestStatus() { return requestStatus; }
    public void setRequestStatus(String requestStatus) { this.requestStatus = requestStatus; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}