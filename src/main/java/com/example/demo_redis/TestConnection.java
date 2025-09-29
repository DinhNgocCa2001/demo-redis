package com.example.demo_redis;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/test")
public class TestConnection {
    private final RedisService redisService;
    @Autowired
    PersonRepository repo;

    @PostMapping("/push-data")
    public String testRedis() {
//        redisService.saveValue(person.getName(), person.getAddress());

        Person rand = new Person("rand", "al'thor");
        rand.setAddress(new Address("emond's field", "andor"));

        repo.save(rand);
        Person personData = repo.findById(rand.getId()).orElseThrow(() -> new RuntimeException("xxxxxx"));
        System.out.println("1111111111111111" + personData.getAddress());
        repo.findById(rand.getId());

        repo.count();

        repo.delete(rand);
        return "oki";
    }

    @PostMapping("/get-data/{nameKey}")
    public String getRedis(@PathVariable("nameKey") String nameKey) {
        return redisService.getValue(nameKey);
    }
}
