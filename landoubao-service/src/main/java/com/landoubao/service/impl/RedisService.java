package com.landoubao.service.impl;

import constant.RedisConstant;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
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

    public void saveUserToken(Long userId, String token) {
        stringRedisTemplate.opsForValue().set(RedisConstant.USER_TOKEN_KEY + userId, token, 7, TimeUnit.DAYS);
    }

    public String getUserToken(Long userId) {
        return stringRedisTemplate.opsForValue().get(RedisConstant.USER_TOKEN_KEY + userId);
    }

    public boolean delUserToken(Long userId) {
        return stringRedisTemplate.delete(RedisConstant.USER_TOKEN_KEY + userId);
    }
}
