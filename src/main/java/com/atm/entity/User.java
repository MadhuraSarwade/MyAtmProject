package com.atm.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;  
    
    @Column(unique = true, nullable = false, length = 50)
    private String username;
    
    @Column(name = "pin_hash", nullable = false, length = 64)
    private String pinHash;
    
    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;
    
    @Column(length = 15)
    private String phone;
    
    @Column(length = 100)
    private String email;
    
    // Constructors
    public User() {}
    
    public User(String username, String pinHash, String fullName, String phone, String email) {
        this.username = username;
        this.pinHash = pinHash;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
    }
    
    // Getters and Setters
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getPinHash() { return pinHash; }
    public void setPinHash(String pinHash) { this.pinHash = pinHash; }
    
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}