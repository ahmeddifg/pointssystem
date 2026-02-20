package com.gt.adloyaltypointsservice.config.redis;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.concurrent.TimeUnit;

@Component
public class BalanceCacheService {

    private static final Logger log = LoggerFactory.getLogger(BalanceCacheService.class);
    private static final String BALANCE_KEY_PREFIX = "balance:";
    private static final long BALANCE_TTL_HOURS = 24;

    private final RedisTemplate<String, Object> redisTemplate;

    public BalanceCacheService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void putBalance(Long internalUserId, int availableBalance) {
        try {
            String key = BALANCE_KEY_PREFIX + internalUserId;
            redisTemplate.opsForValue().set(key, availableBalance, BALANCE_TTL_HOURS, TimeUnit.HOURS);
        } catch (Exception e) {
            log.warn("Failed to put balance in cache for userId={}: {}", internalUserId, e.getMessage());
        }
    }

    public Optional<Integer> getBalance(Long internalUserId) {
        try {
            String key = BALANCE_KEY_PREFIX + internalUserId;
            Object value = redisTemplate.opsForValue().get(key);
            if (value instanceof Integer intVal) {
                return Optional.of(intVal);
            }
            if (value instanceof Number numVal) {
                return Optional.of(numVal.intValue());
            }
            return Optional.empty();
        } catch (Exception e) {
            log.warn("Failed to get balance from cache for userId={}: {}", internalUserId, e.getMessage());
            return Optional.empty();
        }
    }

    public void evictBalance(Long internalUserId) {
        try {
            String key = BALANCE_KEY_PREFIX + internalUserId;
            redisTemplate.delete(key);
        } catch (Exception e) {
            log.warn("Failed to evict balance from cache for userId={}: {}", internalUserId, e.getMessage());
        }
    }
}
