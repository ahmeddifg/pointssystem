package com.gt.adloyaltypointsservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

/**
 * Redis configuration class for the application.
 * 
 * This class configures a RedisTemplate bean that provides a high-level abstraction
 * for interacting with Redis. The template is configured with serializers that
 * convert Java objects to/from Redis storage format.
 * 
 * Key features:
 * - Keys are stored as readable strings (e.g., "user:123")
 * - Values are serialized as JSON, allowing complex objects to be stored directly
 * - Supports both regular key-value pairs and hash data structures
 */
@Configuration
public class RedisConfig {

    /**
     * Creates and configures a RedisTemplate bean for Redis operations.
     * 
     * The template is configured with the following serializers:
     * - StringRedisSerializer for keys: Stores keys as plain text strings
     * - GenericJackson2JsonRedisSerializer for values: Converts Java objects to JSON
     * 
     * This configuration allows you to store Java objects directly without manual
     * serialization. For example:
     * <pre>
     * {@code
     * redisTemplate.opsForValue().set("user:123", userObject);
     * // Redis stores: "user:123" -> {"id":123,"name":"John",...}
     * }
     * </pre>
     * 
     * @param connectionFactory Redis connection factory (auto-configured by Spring Boot)
     * @return Configured RedisTemplate for String keys and Object values
     */
    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory connectionFactory) {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        
        // Set the Redis connection factory
        template.setConnectionFactory(connectionFactory);
        
        // Serialize keys as plain strings (human-readable in Redis CLI)
        template.setKeySerializer(new StringRedisSerializer());
        
        // Serialize values as JSON using Jackson (supports complex objects)
        template.setValueSerializer(new GenericJackson2JsonRedisSerializer());
        
        // Serialize hash keys as plain strings
        template.setHashKeySerializer(new StringRedisSerializer());
        
        // Serialize hash values as JSON
        template.setHashValueSerializer(new GenericJackson2JsonRedisSerializer());
        
        return template;
    }
}
