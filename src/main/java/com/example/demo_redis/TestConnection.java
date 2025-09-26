package com.example.demo_redis;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

@Component
@RequiredArgsConstructor
@RestController
@RequestMapping("/test")
public class TestConnection {
    private final RedisService redisService;

    private final RedisTemplate<String, String> redisTemplate;



    @PostMapping("/push-data")
    public String testRedis(@RequestBody Person person) {
        redisService.saveValue(person.getName(), person.getAddress());
        return "oki";

    }

    @PostMapping("/get-data/{nameKey}")
    public String getRedis(@PathVariable("nameKey") String nameKey) {
        return redisService.getValue(nameKey);

    }
}
