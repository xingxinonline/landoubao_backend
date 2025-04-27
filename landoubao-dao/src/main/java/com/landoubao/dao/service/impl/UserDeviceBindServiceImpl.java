package com.landoubao.dao.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.landoubao.dao.dataobject.UserDeviceBindDO;
import com.landoubao.dao.mapper.UserDeviceBindMapper;
import com.landoubao.dao.service.UserDeviceBindService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserDeviceBindServiceImpl 
    extends ServiceImpl<UserDeviceBindMapper, UserDeviceBindDO>
    implements UserDeviceBindService {
    @Override
    public boolean checkDeviceBindStatus(Long userId, String deviceId) {
        LambdaQueryWrapper<UserDeviceBindDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(UserDeviceBindDO::getUserId, userId);
        lambdaQueryWrapper.eq(UserDeviceBindDO::getDeviceId, deviceId);
        lambdaQueryWrapper.eq(UserDeviceBindDO::getBindStatus, 1).last("limit 1");
        UserDeviceBindDO userDeviceBindDO = getOne(lambdaQueryWrapper);
        return null != userDeviceBindDO;
    }

    @Override
    public List<UserDeviceBindDO> listByUserId(Long userId) {
        LambdaQueryWrapper<UserDeviceBindDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(UserDeviceBindDO::getUserId, userId);
        lambdaQueryWrapper.eq(UserDeviceBindDO::getBindStatus, 1);
        return list(lambdaQueryWrapper);
    }
}