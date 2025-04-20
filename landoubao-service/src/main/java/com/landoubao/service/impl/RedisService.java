package com.landoubao.service.impl;

import constant.RedisConstant;
import jakarta.annotation.Resource;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RedisService {

    @Resource
    private StringRedisTemplate stringRedisTemplate;

    public String getAccessToken() {
        return stringRedisTemplate.opsForValue().get(RedisConstant.ACCESS_TOKEN_KEY);
    }

    public void setAccessToken(String accessToken, long expirationTime, TimeUnit timeUnit) {
        stringRedisTemplate.opsForValue().set(RedisConstant.ACCESS_TOKEN_KEY, accessToken, expirationTime, timeUnit);
    }
}
