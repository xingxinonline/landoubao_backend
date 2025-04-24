package com.landoubao.dao.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.landoubao.dao.dataobject.UserDeviceBindDO;

import java.util.List;

public interface UserDeviceBindService extends IService<UserDeviceBindDO> {
    // 自定义扩展方法
    boolean checkDeviceBindStatus(Long userId, String deviceId);

    List<UserDeviceBindDO> listByUserId(Long userId);


}