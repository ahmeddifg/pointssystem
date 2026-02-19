package com.gt.adloyaltypointsservice.persistence.entities;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "burn_earned_mapping", schema = "loyalty")
public class BurnEarnedMappingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "burn_earned_id")
    private Long burnEarnedId;

    @Column(name = "earn_points_id", nullable = false)
    private Long earnPointsId;

    @Column(name = "burn_trn_id", nullable = false)
    private Long burnTrnId;

    @Column(name = "points_deducted", nullable = false)
    private int pointsDeducted;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = Instant.now();
    }

    public Long getBurnEarnedId() { return burnEarnedId; }
    public void setBurnEarnedId(Long burnEarnedId) { this.burnEarnedId = burnEarnedId; }
    public Long getEarnPointsId() { return earnPointsId; }
    public void setEarnPointsId(Long earnPointsId) { this.earnPointsId = earnPointsId; }
    public Long getBurnTrnId() { return burnTrnId; }
    public void setBurnTrnId(Long burnTrnId) { this.burnTrnId = burnTrnId; }
    public int getPointsDeducted() { return pointsDeducted; }
    public void setPointsDeducted(int pointsDeducted) { this.pointsDeducted = pointsDeducted; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
