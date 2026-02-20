package com.gt.adloyaltypointsservice.config.redis;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.concurrent.TimeUnit;

@Component
public class IdempotencyService {

    private static final Logger log = LoggerFactory.getLogger(IdempotencyService.class);
    private static final String IDEM_KEY_PREFIX = "idem:";
    private static final long IDEM_TTL_HOURS = 24;

    private final RedisTemplate<String, Object> redisTemplate;

    public IdempotencyService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public Optional<String> checkAndStore(String sourceProductId, String productTrnRefId, String correlationId) {
        String key = buildKey(sourceProductId, productTrnRefId);
        try {
            Boolean wasSet = redisTemplate.opsForValue()
                    .setIfAbsent(key, correlationId, IDEM_TTL_HOURS, TimeUnit.HOURS);
            if (Boolean.FALSE.equals(wasSet)) {
                // Key already existed — duplicate
                Object existingCorrelationId = redisTemplate.opsForValue().get(key);
                return Optional.ofNullable(existingCorrelationId != null ? existingCorrelationId.toString() : null);
            }
            return Optional.empty(); // Successfully stored, not a duplicate
        } catch (Exception e) {
            log.warn("Redis idempotency check failed for key={}: {}", key, e.getMessage());
            return Optional.empty(); // Fall through to DB unique constraint
        }
    }

    public boolean exists(String sourceProductId, String productTrnRefId) {
        String key = buildKey(sourceProductId, productTrnRefId);
        try {
            return Boolean.TRUE.equals(redisTemplate.hasKey(key));
        } catch (Exception e) {
            log.warn("Redis idempotency exists check failed for key={}: {}", key, e.getMessage());
            return false;
        }
    }

    private String buildKey(String sourceProductId, String productTrnRefId) {
        return IDEM_KEY_PREFIX + sourceProductId + ":" + productTrnRefId;
    }
}
