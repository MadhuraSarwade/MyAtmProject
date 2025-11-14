package com.atm.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "cardless_sessions")
public class CardlessSession {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer sessionId;
    
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    private String otp;
    
    @Column(name = "expiry_timestamp")
    private LocalDateTime expiryTimestamp;
    
    @Column(name = "is_used")
    private Boolean isUsed;
    
    @Column(name = "withdrawal_status")
    private String withdrawalStatus;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    // Constructors
    public CardlessSession() {}
    
    public CardlessSession(User user, String otp, LocalDateTime expiryTimestamp) {
        this.user = user;
        this.otp = otp;
        this.expiryTimestamp = expiryTimestamp;
        this.isUsed = false;
        this.withdrawalStatus = "Pending";
        this.createdAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Integer getSessionId() { return sessionId; }
    public void setSessionId(Integer sessionId) { this.sessionId = sessionId; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    
    public String getOtp() { return otp; }
    public void setOtp(String otp) { this.otp = otp; }
    
    public LocalDateTime getExpiryTimestamp() { return expiryTimestamp; }
    public void setExpiryTimestamp(LocalDateTime expiryTimestamp) { this.expiryTimestamp = expiryTimestamp; }
    
    public Boolean getIsUsed() { return isUsed; }
    public void setIsUsed(Boolean isUsed) { this.isUsed = isUsed; }
    
    public String getWithdrawalStatus() { return withdrawalStatus; }
    public void setWithdrawalStatus(String withdrawalStatus) { this.withdrawalStatus = withdrawalStatus; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}