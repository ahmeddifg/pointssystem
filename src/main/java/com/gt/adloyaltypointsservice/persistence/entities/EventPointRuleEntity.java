package com.gt.adloyaltypointsservice.persistence.entities;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "event_point_rule", schema = "loyalty")
public class EventPointRuleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rule_id")
    private Long ruleId;

    @Column(name = "source_product_id", nullable = false)
    private Long sourceProductId;

    @Column(name = "event_size_id", nullable = false)
    private Long eventSizeId;

    @Column(name = "event_type_id", nullable = false)
    private Long eventTypeId;

    @Column(name = "earn_points", nullable = false)
    private int earnPoints;

    @Column(name = "burn_points", nullable = false)
    private int burnPoints;

    @Column(name = "is_rule_active", nullable = false)
    private boolean ruleActive;

    @Column(name = "points_expiration_days", nullable = false)
    private int pointsExpirationDays;

    @Column(name = "created_by", length = 100)
    private String createdBy;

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

    public Long getRuleId() { return ruleId; }
    public void setRuleId(Long ruleId) { this.ruleId = ruleId; }
    public Long getSourceProductId() { return sourceProductId; }
    public void setSourceProductId(Long sourceProductId) { this.sourceProductId = sourceProductId; }
    public Long getEventSizeId() { return eventSizeId; }
    public void setEventSizeId(Long eventSizeId) { this.eventSizeId = eventSizeId; }
    public Long getEventTypeId() { return eventTypeId; }
    public void setEventTypeId(Long eventTypeId) { this.eventTypeId = eventTypeId; }
    public int getEarnPoints() { return earnPoints; }
    public void setEarnPoints(int earnPoints) { this.earnPoints = earnPoints; }
    public int getBurnPoints() { return burnPoints; }
    public void setBurnPoints(int burnPoints) { this.burnPoints = burnPoints; }
    public boolean isRuleActive() { return ruleActive; }
    public void setRuleActive(boolean ruleActive) { this.ruleActive = ruleActive; }
    public int getPointsExpirationDays() { return pointsExpirationDays; }
    public void setPointsExpirationDays(int pointsExpirationDays) { this.pointsExpirationDays = pointsExpirationDays; }
    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}
