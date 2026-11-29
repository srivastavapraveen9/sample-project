package com.sample.controller;

import com.sample.service.impl.RedisServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/redis")
@Slf4j
public class RedisController {

    private final RedisServiceImpl redisService;

    public RedisController(RedisServiceImpl redisService) {
        this.redisService = redisService;
    }

    @PostMapping("/save")
    public String save(@RequestParam String key, @RequestParam String value) {
        log.info("Save key: {} and value: {}", key, value);
        redisService.saveData(key, value);
        return "Saved!";
    }

    @GetMapping("/get")
    public String get(@RequestParam String key) {
        return redisService.getData(key);
    }
}