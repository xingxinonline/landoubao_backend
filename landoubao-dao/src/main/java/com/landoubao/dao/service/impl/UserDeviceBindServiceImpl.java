package com.landoubao.dao.service.impl;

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
        return lambdaQuery()
                .eq(UserDeviceBindDO::getUserId, userId)
                .eq(UserDeviceBindDO::getDeviceId, deviceId)
                .eq(UserDeviceBindDO::getBindStatus, 1)
                .exists();
    }

    @Override
    public List<UserDeviceBindDO> listByUserId(Long userId) {
        return list(lambdaQuery()
                .eq(UserDeviceBindDO::getUserId, userId)
                .eq(UserDeviceBindDO::getBindStatus, 1));
    }
}