package com.landoubao.api.biz.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.landoubao.api.biz.DeviceBiz;
import com.landoubao.api.dto.request.DeviceBindReq;
import com.landoubao.api.dto.request.DeviceIdReq;
import com.landoubao.api.dto.request.DeviceIdStatusUpdateReq;
import com.landoubao.api.dto.result.DeviceCodeResp;
import com.landoubao.api.dto.result.DeviceInfoDTO;
import com.landoubao.common.enuns.ResponseCodeEnum;
import com.landoubao.common.exception.BaseCoreException;
import com.landoubao.dao.dataobject.DeviceInfoDO;
import com.landoubao.dao.service.DeviceInfoService;
import constant.RedisConstant;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class DeviceBizImpl implements DeviceBiz {
    @Resource
    private StringRedisTemplate stringRedisTemplate;

    @Resource
    private DeviceInfoService deviceInfoService;

    @Override
    public DeviceCodeResp getCode(DeviceIdReq req) {
        DeviceCodeResp deviceCodeResp = new DeviceCodeResp();
        // 生成六位随机整数验证码0到999999之间的随机整数
        int randomCode = new java.util.Random().nextInt(999999);
        // 格式化为六位字符串
        String code = String.format("%06d", randomCode);
        deviceCodeResp.setCode(code);
        // 保存redis key 过期时间30分钟
        stringRedisTemplate.opsForValue().set(RedisConstant.DEVICE_CODE_KEY + req.getDeviceId(), code, 30, TimeUnit.MINUTES);
        return deviceCodeResp;
    }

    @Override
    public Boolean bind(DeviceBindReq req) {
        // 设备是否存在
        LambdaQueryWrapper<DeviceInfoDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(DeviceInfoDO::getDeviceId, req.getDeviceId());
        lambdaQueryWrapper.last("limit 1");
        DeviceInfoDO deviceInfoDO = deviceInfoService.getOne(lambdaQueryWrapper);
        if (deviceInfoDO == null) {
            throw new BaseCoreException(ResponseCodeEnum.DEVICE_IS_NOT_EXIST);
        }
        // 设备是否已经绑定
        if (deviceInfoDO.getBindStatus() == 1) {
            throw new BaseCoreException(ResponseCodeEnum.DEVICE_IS_BIND);
        }

        // 验证码是否存在
        if (!stringRedisTemplate.hasKey(RedisConstant.DEVICE_CODE_KEY + req.getDeviceId())) {
            throw new BaseCoreException(ResponseCodeEnum.DEVICE_CODE_IS_NOT_EXIST);
        }
            // 验证码是否正确
        if (stringRedisTemplate.opsForValue().get(RedisConstant.DEVICE_CODE_KEY + req.getDeviceId()).equals(req.getCode())) {
            // 绑定设备
           // TODO: 绑定设备
        }else {
            throw new BaseCoreException(ResponseCodeEnum.DEVICE_CODE_IS_ERROR);
        }
        return Boolean.TRUE;
    }

    @Override
    public Boolean unbind(DeviceIdReq req) {
        return null;
    }

    @Override
    public List<DeviceInfoDTO> bindList() {
        return List.of();
    }

    @Override
    public DeviceInfoDTO detail(DeviceIdReq req) {
        LambdaQueryWrapper<DeviceInfoDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(DeviceInfoDO::getDeviceId, req.getDeviceId());
        DeviceInfoDO byId = deviceInfoService.getOne(lambdaQueryWrapper);
        if (byId == null) {
            throw new BaseCoreException(ResponseCodeEnum.DEVICE_IS_NOT_EXIST);
        }
        return BeanUtil.copyProperties(byId, DeviceInfoDTO.class);
    }

    @Override
    public Boolean statusUpdate(DeviceIdStatusUpdateReq req) {
        LambdaUpdateWrapper<DeviceInfoDO> lambdaUpdateWrapper = new LambdaUpdateWrapper<>();
        lambdaUpdateWrapper.eq(DeviceInfoDO::getDeviceId, req.getDeviceId());
        lambdaUpdateWrapper.set(DeviceInfoDO::getOnlineStatus, req.getOnlineStatus());
        return deviceInfoService.update(lambdaUpdateWrapper);
    }
}
