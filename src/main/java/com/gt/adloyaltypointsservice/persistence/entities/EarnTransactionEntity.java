package com.gt.adloyaltypointsservice.persistence.entities;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;

@Entity
@Table(name = "earn_transaction", schema = "loyalty")
public class EarnTransactionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "earn_trn_id")
    private Long earnTrnId;

    @Column(name = "user_internal_id", nullable = false)
    private Long userInternalId;

    @Column(name = "rule_id", nullable = false)
    private Long ruleId;

    @Column(name = "event_size_id", nullable = false)
    private Long eventSizeId;

    @Column(name = "event_type_id", nullable = false)
    private Long eventTypeId;

    @Column(name = "source_product_id", nullable = false)
    private Long sourceProductId;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "rule_snapshot", nullable = false, columnDefinition = "jsonb")
    private String ruleSnapshot;

    @Column(name = "points_earned", nullable = false)
    private int pointsEarned;

    @Column(name = "product_trn_ref_id", nullable = false, length = 200)
    private String productTrnRefId;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = Instant.now();
    }

    public Long getEarnTrnId() { return earnTrnId; }
    public void setEarnTrnId(Long earnTrnId) { this.earnTrnId = earnTrnId; }
    public Long getUserInternalId() { return userInternalId; }
    public void setUserInternalId(Long userInternalId) { this.userInternalId = userInternalId; }
    public Long getRuleId() { return ruleId; }
    public void setRuleId(Long ruleId) { this.ruleId = ruleId; }
    public Long getEventSizeId() { return eventSizeId; }
    public void setEventSizeId(Long eventSizeId) { this.eventSizeId = eventSizeId; }
    public Long getEventTypeId() { return eventTypeId; }
    public void setEventTypeId(Long eventTypeId) { this.eventTypeId = eventTypeId; }
    public Long getSourceProductId() { return sourceProductId; }
    public void setSourceProductId(Long sourceProductId) { this.sourceProductId = sourceProductId; }
    public String getRuleSnapshot() { return ruleSnapshot; }
    public void setRuleSnapshot(String ruleSnapshot) { this.ruleSnapshot = ruleSnapshot; }
    public int getPointsEarned() { return pointsEarned; }
    public void setPointsEarned(int pointsEarned) { this.pointsEarned = pointsEarned; }
    public String getProductTrnRefId() { return productTrnRefId; }
    public void setProductTrnRefId(String productTrnRefId) { this.productTrnRefId = productTrnRefId; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
