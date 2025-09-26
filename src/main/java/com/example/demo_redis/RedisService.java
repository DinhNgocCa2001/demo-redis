package com.example.demo_redis;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class RedisService {
    private final RedisTemplate<String, String> redisTemplate;

    public RedisService(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    /**
     * Ghi dữ liệu vào Redis
     */
    public void saveValue(String key, String value) {
        redisTemplate.opsForValue().set(key, value); // ép gọi Redis
        log.info("Pushed key: {}, value: {}", key, value);
    }

    /**
     * Đọc dữ liệu từ Redis
     */
    public String getValue(String key) {
        String value = redisTemplate.opsForValue().get(key);
        log.info("Fetched key: {}, value: {}", key, value);
        return value;
    }
}
