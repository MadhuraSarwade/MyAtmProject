package com.atm.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cash_inventory")
@IdClass(CashInventoryId.class)
public class CashInventory {
    @Id
    @ManyToOne
    @JoinColumn(name = "atm_id", nullable = false)
    private ATM atm;
    
    @Id
    @Column(nullable = false)
    private Integer denomination;
    
    @Column(nullable = false)
    private Integer quantity;
    
    // Constructors
    public CashInventory() {}
    
    public CashInventory(ATM atm, Integer denomination, Integer quantity) {
        this.atm = atm;
        this.denomination = denomination;
        this.quantity = quantity;
    }
    
    // Getters and Setters
    public ATM getAtm() { return atm; }
    public void setAtm(ATM atm) { this.atm = atm; }
    
    public Integer getDenomination() { return denomination; }
    public void setDenomination(Integer denomination) { this.denomination = denomination; }
    
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}

class CashInventoryId implements java.io.Serializable {
    private Long atm;
    private Integer denomination;
    
    public CashInventoryId() {}
    
    public CashInventoryId(Long atm, Integer denomination) {
        this.atm = atm;
        this.denomination = denomination;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CashInventoryId that = (CashInventoryId) o;
        return atm.equals(that.atm) && denomination.equals(that.denomination);
    }
    
    @Override
    public int hashCode() {
        return java.util.Objects.hash(atm, denomination);
    }
}