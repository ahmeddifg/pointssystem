package com.gt.adloyaltypointsservice.persistence.entities;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "source_product", schema = "loyalty")
public class SourceProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "source_product_id")
    private Long sourceProductId;

    @Column(name = "user_business_id", nullable = false)
    private Long userBusinessId;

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

    public Long getSourceProductId() { return sourceProductId; }
    public void setSourceProductId(Long sourceProductId) { this.sourceProductId = sourceProductId; }
    public Long getUserBusinessId() { return userBusinessId; }
    public void setUserBusinessId(Long userBusinessId) { this.userBusinessId = userBusinessId; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}
