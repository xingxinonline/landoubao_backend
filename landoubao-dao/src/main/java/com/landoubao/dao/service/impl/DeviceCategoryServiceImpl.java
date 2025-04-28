package com.landoubao.dao.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.landoubao.dao.dataobject.DeviceCategoryDO;
import com.landoubao.dao.mapper.DeviceCategoryMapper;
import com.landoubao.dao.service.DeviceCategoryService;
import org.springframework.stereotype.Service;

@Service
public class DeviceCategoryServiceImpl extends ServiceImpl<DeviceCategoryMapper, DeviceCategoryDO> implements DeviceCategoryService {
    @Override
    public DeviceCategoryDO getByDeviceType(Integer deviceType) {
        LambdaQueryWrapper<DeviceCategoryDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(DeviceCategoryDO::getDeviceType, deviceType);
        return getOne(lambdaQueryWrapper);
    }
}