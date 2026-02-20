package com.gt.adloyaltypointsservice.persistence.entities;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "loyalty_user", schema = "loyalty")
public class LoyaltyUserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "internal_user_id")
    private Long internalUserId;

    @Column(name = "user_business_id", nullable = false, unique = true)
    private String userBusinessId;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @PrePersist
    protected void onCreate() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = Instant.now();
    }

    public Long getInternalUserId() { return internalUserId; }
    public void setInternalUserId(Long internalUserId) { this.internalUserId = internalUserId; }
    public String getUserBusinessId() { return userBusinessId; }
    public void setUserBusinessId(String userBusinessId) { this.userBusinessId = userBusinessId; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}
