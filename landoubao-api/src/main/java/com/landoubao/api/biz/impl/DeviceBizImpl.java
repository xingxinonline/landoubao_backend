package com.landoubao.api.biz.impl;

import com.landoubao.api.biz.DeviceBiz;
import com.landoubao.api.dto.request.DeviceBindReq;
import com.landoubao.api.dto.request.DeviceIdReq;
import com.landoubao.api.dto.request.DeviceIdStatusUpdateReq;
import com.landoubao.api.dto.result.DeviceCodeResp;
import com.landoubao.api.dto.result.DeviceInfoDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class DeviceBizImpl implements DeviceBiz {
    @Resource
    private StringRedisTemplate stringRedisTemplate;

    @Override
    public DeviceCodeResp getCode(DeviceIdReq req) {
        // 给设备发送验证码 1. 生成验证码保存redis key为设备id  2. 返回验证码
        // 生成六位验证码
        String code = String.valueOf(Math.random()).substring(2, 8);
        return null;
    }

    @Override
    public void bind(DeviceBindReq req) {

    }

    @Override
    public DeviceCodeResp unbind(DeviceIdReq req) {
        return null;
    }

    @Override
    public List<DeviceInfoDTO> bindList() {
        return List.of();
    }

    @Override
    public DeviceInfoDTO detail(DeviceIdReq req) {
        return null;
    }

    @Override
    public DeviceInfoDTO statusUpdate(DeviceIdStatusUpdateReq req) {
        return null;
    }
}
