package com.gt.adloyaltypointsservice.persistence.entities;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "user_earned_points_status", schema = "loyalty")
public class UserEarnedPointsStatusEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "earn_points_id")
    private Long earnPointsId;

    @Column(name = "earn_trn_id", nullable = false)
    private Long earnTrnId;

    @Column(name = "points_earned", nullable = false)
    private int pointsEarned;

    @Column(name = "points_earned_final", nullable = false)
    private int pointsEarnedFinal;

    @Column(name = "points_status", nullable = false, columnDefinition = "loyalty.points_status")
    @Enumerated(EnumType.STRING)
    private PointsStatusEnum pointsStatus;

    @Column(name = "earned_at", nullable = false)
    private Instant earnedAt;

    @Column(name = "expire_at", nullable = false)
    private Instant expireAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    protected void onCreate() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
        if (this.earnedAt == null) this.earnedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = Instant.now();
    }

    public enum PointsStatusEnum {
        ACTIVE, EXPIRED, FULL_REDEEMED, PARTIALLY_REDEEMED
    }

    public Long getEarnPointsId() { return earnPointsId; }
    public void setEarnPointsId(Long earnPointsId) { this.earnPointsId = earnPointsId; }
    public Long getEarnTrnId() { return earnTrnId; }
    public void setEarnTrnId(Long earnTrnId) { this.earnTrnId = earnTrnId; }
    public int getPointsEarned() { return pointsEarned; }
    public void setPointsEarned(int pointsEarned) { this.pointsEarned = pointsEarned; }
    public int getPointsEarnedFinal() { return pointsEarnedFinal; }
    public void setPointsEarnedFinal(int pointsEarnedFinal) { this.pointsEarnedFinal = pointsEarnedFinal; }
    public PointsStatusEnum getPointsStatus() { return pointsStatus; }
    public void setPointsStatus(PointsStatusEnum pointsStatus) { this.pointsStatus = pointsStatus; }
    public Instant getEarnedAt() { return earnedAt; }
    public void setEarnedAt(Instant earnedAt) { this.earnedAt = earnedAt; }
    public Instant getExpireAt() { return expireAt; }
    public void setExpireAt(Instant expireAt) { this.expireAt = expireAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
