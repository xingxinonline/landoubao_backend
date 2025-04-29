package com.landoubao.dao.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.landoubao.dao.dataobject.DeviceInfoDO;
import com.landoubao.dao.mapper.DeviceInfoMapper;
import com.landoubao.dao.service.DeviceInfoService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

@Service
public class DeviceInfoServiceImpl extends ServiceImpl<DeviceInfoMapper, DeviceInfoDO> implements DeviceInfoService {

    @Override
    public DeviceInfoDO getByDeviceId(String deviceId) {
        if (StringUtils.isNotEmpty(deviceId)) {
            LambdaQueryWrapper<DeviceInfoDO> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(DeviceInfoDO::getDeviceId, deviceId);
            queryWrapper.last("limit 1");
            return getOne(queryWrapper);
        }
        return new DeviceInfoDO();
    }

    @Override
    public List<DeviceInfoDO> listByDeviceIds(List<String> deviceIds) {
        if (CollectionUtils.isEmpty(deviceIds)) {
            return new ArrayList<>();
        }
        LambdaQueryWrapper<DeviceInfoDO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(DeviceInfoDO::getDeviceId, deviceIds);
        return list(queryWrapper);
    }
}
