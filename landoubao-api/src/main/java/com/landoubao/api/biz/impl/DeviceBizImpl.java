package com.landoubao.api.biz.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.landoubao.api.biz.DeviceBiz;
import com.landoubao.api.dto.request.*;
import com.landoubao.api.dto.result.DeviceCodeResp;
import com.landoubao.api.dto.result.DeviceInfoDTO;
import com.landoubao.api.dto.result.PageInfo;
import com.landoubao.api.handler.PageUtil;
import com.landoubao.common.enums.ResponseCodeEnum;
import com.landoubao.common.exception.BaseCoreException;
import com.landoubao.common.util.UserContextHolder;
import com.landoubao.dao.dataobject.DeviceCategoryDO;
import com.landoubao.dao.dataobject.DeviceInfoDO;
import com.landoubao.dao.dataobject.UserDeviceBindDO;
import com.landoubao.dao.service.DeviceCategoryService;
import com.landoubao.dao.service.DeviceInfoService;
import com.landoubao.dao.service.UserDeviceBindService;
import constant.RedisConstant;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Slf4j
public class DeviceBizImpl implements DeviceBiz {
    @Resource
    private StringRedisTemplate stringRedisTemplate;

    @Resource
    private DeviceInfoService deviceInfoService;

    @Resource
    private UserDeviceBindService userDeviceBindService;

    @Resource
    private DeviceCategoryService deviceCategoryService;

    private final Integer LAN_DOU_BAO_DEVICE_TYPE = 1;

    @Override
    public DeviceCodeResp getCode(DeviceIdReq req) {
        DeviceCodeResp deviceCodeResp = new DeviceCodeResp();
        // 生成六位随机整数验证码0到999999之间的随机整数
        int randomCode = new java.util.Random().nextInt(999999);
        // 格式化为六位字符串
        String code = String.format("%06d", randomCode);
        deviceCodeResp.setCode(code);
        // 保存redis key 过期时间7天
        stringRedisTemplate.opsForValue().set(RedisConstant.DEVICE_CODE_KEY + code, req.getDeviceId() , 7, TimeUnit.DAYS);
        return deviceCodeResp;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean bindByCode(DeviceCodeBindReq req) {
        String redisKey = RedisConstant.DEVICE_CODE_KEY + req.getCode();
        // 验证码是否存在
        if (!stringRedisTemplate.hasKey(redisKey)) {
            throw new BaseCoreException(ResponseCodeEnum.DEVICE_CODE_IS_ERROR);
        }
        String deviceId = stringRedisTemplate.opsForValue().get(redisKey);

        // 设备是否存在
        LambdaQueryWrapper<DeviceInfoDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(DeviceInfoDO::getDeviceId, deviceId);
        lambdaQueryWrapper.last("limit 1");
        DeviceInfoDO deviceInfoDO = deviceInfoService.getOne(lambdaQueryWrapper);
        if (deviceInfoDO == null) {
            throw new BaseCoreException(ResponseCodeEnum.DEVICE_IS_NOT_EXIST);
        }
        // 设备是否已经绑定
        if (deviceInfoDO.getBindStatus() == 1) {
            throw new BaseCoreException(ResponseCodeEnum.DEVICE_IS_BIND);
        }
        Long userId = UserContextHolder.getUserId();
        stringRedisTemplate.delete(redisKey);
        // 绑定设备
        UserDeviceBindDO userDeviceBindDO = new UserDeviceBindDO();
        userDeviceBindDO.setDeviceName(deviceInfoDO.getDeviceName());
        userDeviceBindDO.setUserId(userId);
        userDeviceBindDO.setDeviceId(deviceId);
        userDeviceBindDO.setBindStatus(1);
        userDeviceBindDO.setBindTime(new Date());
        userDeviceBindDO.setBindCode(req.getCode());
        userDeviceBindService.save(userDeviceBindDO);
        DeviceInfoDO updateDeviceInfoDO = new DeviceInfoDO();
        updateDeviceInfoDO.setUserId(userId);
        updateDeviceInfoDO.setBindStatus(1);
        updateDeviceInfoDO.setActiveTime(new Date());
        updateDeviceInfoDO.setId(deviceInfoDO.getId());
        deviceInfoService.updateById(updateDeviceInfoDO);
        return Boolean.TRUE;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean unbind(DeviceIdReq req) {
        LambdaQueryWrapper<UserDeviceBindDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(UserDeviceBindDO::getUserId, UserContextHolder.getUserId());
        lambdaQueryWrapper.eq(UserDeviceBindDO::getDeviceId, req.getDeviceId());
        List<UserDeviceBindDO> list = userDeviceBindService.list(lambdaQueryWrapper);
        if (CollectionUtil.isEmpty(list)) {
            throw new BaseCoreException(ResponseCodeEnum.DEVICE_IS_NOT_EXIST);
        }
        LambdaUpdateWrapper<UserDeviceBindDO> lambdaUpdateWrapper = new LambdaUpdateWrapper<>();
        lambdaUpdateWrapper.in(UserDeviceBindDO::getId, list.stream().map(UserDeviceBindDO::getId).toList());
        lambdaUpdateWrapper.set(UserDeviceBindDO::getIsDeleted, 1);
        lambdaUpdateWrapper.set(UserDeviceBindDO::getUnbindTime, new Date());
        userDeviceBindService.update(lambdaUpdateWrapper);

        deviceInfoService.update(new LambdaUpdateWrapper<DeviceInfoDO>()
                .eq(DeviceInfoDO::getDeviceId, req.getDeviceId())
                .set(DeviceInfoDO::getBindStatus, 0)
        );
        stringRedisTemplate.delete(RedisConstant.DEVICE_INFO_KEY + req.getDeviceId());
        return Boolean.TRUE;
    }

    @Override
    public List<DeviceInfoDTO> bindList() {
        List<DeviceInfoDTO> deviceInfoDTOS = new ArrayList<>();
        List<UserDeviceBindDO> userDeviceBindDOS = userDeviceBindService.listByUserId(UserContextHolder.getUserId());
        if (CollectionUtil.isEmpty(userDeviceBindDOS)) {
            return deviceInfoDTOS;
        }
        Map<String, UserDeviceBindDO> userDeviceBindDOMap = userDeviceBindDOS.stream().collect(Collectors.toMap(UserDeviceBindDO::getDeviceId, Function.identity(), (k1, k2) -> k1));
        List<String> deviceIds = userDeviceBindDOS.stream().map(UserDeviceBindDO::getDeviceId).distinct().collect(Collectors.toList());
        List<DeviceInfoDO> deviceInfoDOS = deviceInfoService.listByDeviceIds(deviceIds);
        if (CollectionUtil.isEmpty(deviceInfoDOS)) {
            return deviceInfoDTOS;
        }
        deviceInfoDOS.forEach(deviceInfoDO -> {
            UserDeviceBindDO userDeviceBindDO = userDeviceBindDOMap.get(deviceInfoDO.getDeviceId());
            DeviceInfoDTO deviceInfoDTO = BeanUtil.copyProperties(deviceInfoDO, DeviceInfoDTO.class);
            if (userDeviceBindDO != null) {
                deviceInfoDTO.setDeviceName(userDeviceBindDO.getDeviceName());
            }
            deviceInfoDTOS.add(deviceInfoDTO);
        });
        return deviceInfoDTOS;
    }

    @Override
    public DeviceInfoDTO detail(DeviceIdReq req) {
        // 查询缓存
        String deviceInoJsonStr = stringRedisTemplate.opsForValue().get(RedisConstant.DEVICE_INFO_KEY + req.getDeviceId());
        if (StringUtils.isNotEmpty(deviceInoJsonStr)) {
            return JSON.parseObject(deviceInoJsonStr, DeviceInfoDTO.class);
        }
        DeviceInfoDO byId = deviceInfoService.getByDeviceId(req.getDeviceId());
        if (byId == null) {
            throw new BaseCoreException(ResponseCodeEnum.DEVICE_IS_NOT_EXIST);
        }
        DeviceInfoDTO deviceInfoDTO = BeanUtil.copyProperties(byId, DeviceInfoDTO.class);
        deviceInfoDTO.setActiveDate(byId.getActiveTime());
        stringRedisTemplate.opsForValue().set(RedisConstant.DEVICE_INFO_KEY + req.getDeviceId(), JSON.toJSONString(deviceInfoDTO), 30, TimeUnit.MINUTES);
        return deviceInfoDTO;
    }

    @Override
    public Boolean statusUpdate(DeviceIdStatusUpdateReq req) {
        DeviceInfoDO byId = deviceInfoService.getByDeviceId(req.getDeviceId());
        if (byId == null) {
            throw new BaseCoreException(ResponseCodeEnum.DEVICE_IS_NOT_EXIST);
        }
        LambdaUpdateWrapper<DeviceInfoDO> lambdaUpdateWrapper = new LambdaUpdateWrapper<>();
        lambdaUpdateWrapper.eq(DeviceInfoDO::getDeviceId, req.getDeviceId());
        lambdaUpdateWrapper.set(req.getOnlineStatus() != null, DeviceInfoDO::getOnlineStatus, req.getOnlineStatus());
        lambdaUpdateWrapper.set(req.getVoltagePercentage() != null, DeviceInfoDO::getVoltagePercentage, req.getVoltagePercentage());
        if (req.getOnlineStatus() != null || req.getVoltagePercentage() != null) {
            deviceInfoService.update(lambdaUpdateWrapper);
            stringRedisTemplate.delete(RedisConstant.DEVICE_INFO_KEY + req.getDeviceId());
        }
        return Boolean.TRUE;
    }

    @Override
    public Boolean save(DeviceSaveReq req) {
        DeviceInfoDO deviceInfoDO = BeanUtil.copyProperties(req, DeviceInfoDO.class);
        DeviceCategoryDO byDeviceType = deviceCategoryService.getByDeviceType(LAN_DOU_BAO_DEVICE_TYPE);
        if (byDeviceType == null) {
            throw new BaseCoreException(ResponseCodeEnum.DEVICE_TYPE_NOT_EXIST);
        }
        DeviceInfoDO byDeviceId = deviceInfoService.getByDeviceId(req.getDeviceId());
        if (byDeviceId != null) {
            DeviceInfoDO updateDeviceInfoDO = new DeviceInfoDO();
            updateDeviceInfoDO.setId(byDeviceId.getId());
            if (StringUtils.isNotEmpty(req.getMacAddress()) || StringUtils.isNotEmpty(req.getFirmwareVersion())) {
                updateDeviceInfoDO.setMacAddress(req.getMacAddress());
                updateDeviceInfoDO.setFirmwareVersion(req.getFirmwareVersion());
                return deviceInfoService.updateById(updateDeviceInfoDO);
            }
            return Boolean.TRUE;
        }else {
            deviceInfoDO.setDeviceName(byDeviceType.getDeviceName());
            deviceInfoDO.setDetailImage(byDeviceType.getDetailImage());
            deviceInfoDO.setAvatarUrl(byDeviceType.getAvatarUrl());
            deviceInfoService.save(deviceInfoDO);
            return Boolean.TRUE;
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateUserDeviceInfo(UserDeviceUpdateReq req) {
        Long userId = UserContextHolder.getUserId();
        // 设备信息存在
        DeviceInfoDO byDeviceId = deviceInfoService.getByDeviceId(req.getDeviceId());
        if (byDeviceId == null) {
            throw new BaseCoreException(ResponseCodeEnum.DEVICE_IS_NOT_EXIST);
        }
        if (!userDeviceBindService.checkDeviceBindStatus(userId, req.getDeviceId())) {
            throw new BaseCoreException(ResponseCodeEnum.DEVICE_IS_NOT_EXIST);
        }
        LambdaUpdateWrapper<UserDeviceBindDO> lambdaUpdateWrapper = new LambdaUpdateWrapper<>();
        lambdaUpdateWrapper.eq(UserDeviceBindDO::getUserId, userId);
        lambdaUpdateWrapper.eq(UserDeviceBindDO::getDeviceId, req.getDeviceId());
        userDeviceBindService.update(lambdaUpdateWrapper);
        stringRedisTemplate.delete(RedisConstant.DEVICE_INFO_KEY + req.getDeviceId());
        return Boolean.TRUE;
    }

    @Override
    public Boolean bindByDeviceId(DeviceBindReq req) {
        // 设备是否存在
        LambdaQueryWrapper<DeviceInfoDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(DeviceInfoDO::getDeviceId, req.getDeviceId());
        lambdaQueryWrapper.last("limit 1");
        DeviceInfoDO deviceInfoDO = deviceInfoService.getOne(lambdaQueryWrapper);
        DeviceCategoryDO byDeviceType = deviceCategoryService.getByDeviceType(1);

        // 保存设备 默认都是蓝豆包设备
        if (deviceInfoDO == null) {
            deviceInfoDO = new DeviceInfoDO();
            deviceInfoDO.setDeviceId(req.getDeviceId());
            deviceInfoDO.setDeviceType(1);
            deviceInfoDO.setAvatarUrl(byDeviceType.getAvatarUrl());
            deviceInfoDO.setDetailImage(byDeviceType.getDetailImage());
            deviceInfoDO.setBindStatus(0);
            deviceInfoDO.setDeviceName(byDeviceType.getDeviceName());
            deviceInfoService.save(deviceInfoDO);
        }
        // 设备是否已经绑定
        if (deviceInfoDO.getBindStatus() == 1) {
            throw new BaseCoreException(ResponseCodeEnum.DEVICE_IS_BIND);
        }
        Long userId = UserContextHolder.getUserId();
        // 绑定设备
        UserDeviceBindDO userDeviceBindDO = new UserDeviceBindDO();
        userDeviceBindDO.setDeviceName(byDeviceType.getDeviceName());
        userDeviceBindDO.setUserId(userId);
        userDeviceBindDO.setDeviceId(req.getDeviceId());
        userDeviceBindDO.setBindStatus(1);
        userDeviceBindDO.setBindTime(new Date());
        userDeviceBindService.save(userDeviceBindDO);
        DeviceInfoDO updateDeviceInfoDO = new DeviceInfoDO();
        updateDeviceInfoDO.setBindStatus(1);
        updateDeviceInfoDO.setUserId(userId);
        updateDeviceInfoDO.setActiveTime(new Date());
        updateDeviceInfoDO.setId(deviceInfoDO.getId());
        updateDeviceInfoDO.setOnlineStatus(0);
        deviceInfoService.updateById(updateDeviceInfoDO);
        stringRedisTemplate.delete(RedisConstant.DEVICE_INFO_KEY + req.getDeviceId());
        return Boolean.TRUE;
    }

    @Override
    public void saveBaseInfo(DeviceBindReq req) {
        // 设备是否存在
        LambdaQueryWrapper<DeviceInfoDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(DeviceInfoDO::getDeviceId, req.getDeviceId());
        lambdaQueryWrapper.last("limit 1");
        DeviceInfoDO deviceInfoDO = deviceInfoService.getOne(lambdaQueryWrapper);
        DeviceCategoryDO byDeviceType = deviceCategoryService.getByDeviceType(1);
        // 保存设备 默认都是蓝豆包设备
        if (deviceInfoDO == null) {
            deviceInfoDO = new DeviceInfoDO();
            deviceInfoDO.setDeviceId(req.getDeviceId());
            deviceInfoDO.setDeviceType(1);
            deviceInfoDO.setAvatarUrl(byDeviceType.getAvatarUrl());
            deviceInfoDO.setDetailImage(byDeviceType.getDetailImage());
            deviceInfoDO.setBindStatus(0);
            deviceInfoDO.setDeviceName(byDeviceType.getDeviceName());
            deviceInfoService.save(deviceInfoDO);
        }
    }

    @Override
    public PageInfo<DeviceInfoDTO> page(DevicePageReq req) {
        // 验证分页参数
        if (req == null) {
            req = new DevicePageReq();
        }
        int pageIndex = req.getPageIndex() <= 0 ? 1 : req.getPageIndex();
        int pageSize = req.getPageSize() <= 0 ? 10 : req.getPageSize();

        LambdaQueryWrapper<DeviceInfoDO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(null != req.getUserId(), DeviceInfoDO::getUserId, req.getUserId());
        queryWrapper.eq(null != req.getBindStatus(), DeviceInfoDO::getBindStatus, req.getBindStatus());
        queryWrapper.eq(null != req.getOnlineStatus(), DeviceInfoDO::getOnlineStatus, req.getOnlineStatus());
        queryWrapper.eq(null != req.getDeviceType(), DeviceInfoDO::getDeviceType, req.getDeviceType());
        queryWrapper.eq(StringUtils.isNotEmpty(req.getDeviceId()), DeviceInfoDO::getDeviceId, req.getDeviceId());
        queryWrapper.eq(DeviceInfoDO::getIsDeleted, 0); // 确保逻辑删除条件
        queryWrapper.orderByDesc(DeviceInfoDO::getId);

        Page<DeviceInfoDO> page = deviceInfoService.page(new Page<>(pageIndex, pageSize), queryWrapper);
        return PageUtil.toPageInfo(page, DeviceInfoDTO.class);
    }
}
