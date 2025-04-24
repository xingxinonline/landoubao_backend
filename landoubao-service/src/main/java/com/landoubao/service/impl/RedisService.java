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

    public void saveUserToken(String token) {
        stringRedisTemplate.opsForValue().set(RedisConstant.USER_TOKEN_KEY + token, "1", 7, TimeUnit.DAYS);
    }

    public boolean userTokenExists(String token) {
        String userId = stringRedisTemplate.opsForValue().get(RedisConstant.USER_TOKEN_KEY + token);
        return StringUtils.isNotEmpty(userId);
    }
}
