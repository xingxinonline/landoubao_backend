package com.landoubao.dao.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.landoubao.dao.dataobject.DeviceInfoDO;
import com.landoubao.dao.mapper.DeviceInfoMapper;
import com.landoubao.dao.service.DeviceInfoService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

@Service
public class DeviceInfoServiceImpl extends ServiceImpl<DeviceInfoMapper, DeviceInfoDO> implements DeviceInfoService {

    @Override
    public DeviceInfoDO getByDeviceId(String deviceId) {
        if (StringUtils.isNotEmpty(deviceId)) {
            return getOne(lambdaQuery().eq(DeviceInfoDO::getDeviceId, deviceId).last("limit 1"));
        }
        return new DeviceInfoDO();
    }
}
