package com.gt.adloyaltypointsservice.persistence.entities;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "user_current_points", schema = "loyalty")
public class UserCurrentPointsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "balance_id")
    private Long balanceId;

    @Column(name = "internal_user_id", nullable = false, unique = true)
    private Long internalUserId;

    @Column(name = "available_balance", nullable = false)
    private int availableBalance;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @PrePersist
    protected void onCreate() {
        this.updatedAt = Instant.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = Instant.now();
    }

    public Long getBalanceId() { return balanceId; }
    public void setBalanceId(Long balanceId) { this.balanceId = balanceId; }
    public Long getInternalUserId() { return internalUserId; }
    public void setInternalUserId(Long internalUserId) { this.internalUserId = internalUserId; }
    public int getAvailableBalance() { return availableBalance; }
    public void setAvailableBalance(int availableBalance) { this.availableBalance = availableBalance; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}
