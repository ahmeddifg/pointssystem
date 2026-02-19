package com.gt.adloyaltypointsservice.persistence.entities;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "user_product_mapping", schema = "loyalty")
@IdClass(UserProductMappingEntity.UserProductMappingId.class)
public class UserProductMappingEntity {

    @Id
    @Column(name = "internal_user_id")
    private Long internalUserId;

    @Id
    @Column(name = "source_product_id")
    private Long sourceProductId;

    @Column(name = "user_product_external_id", nullable = false, length = 200)
    private String userProductExternalId;

    public Long getInternalUserId() { return internalUserId; }
    public void setInternalUserId(Long internalUserId) { this.internalUserId = internalUserId; }
    public Long getSourceProductId() { return sourceProductId; }
    public void setSourceProductId(Long sourceProductId) { this.sourceProductId = sourceProductId; }
    public String getUserProductExternalId() { return userProductExternalId; }
    public void setUserProductExternalId(String userProductExternalId) { this.userProductExternalId = userProductExternalId; }

    public static class UserProductMappingId implements Serializable {
        private Long internalUserId;
        private Long sourceProductId;

        public UserProductMappingId() {}

        public UserProductMappingId(Long internalUserId, Long sourceProductId) {
            this.internalUserId = internalUserId;
            this.sourceProductId = sourceProductId;
        }

        public Long getInternalUserId() { return internalUserId; }
        public void setInternalUserId(Long internalUserId) { this.internalUserId = internalUserId; }
        public Long getSourceProductId() { return sourceProductId; }
        public void setSourceProductId(Long sourceProductId) { this.sourceProductId = sourceProductId; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            UserProductMappingId that = (UserProductMappingId) o;
            return Objects.equals(internalUserId, that.internalUserId) &&
                   Objects.equals(sourceProductId, that.sourceProductId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(internalUserId, sourceProductId);
        }
    }
}
