package com.landoubao.dao.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.landoubao.dao.dataobject.DeviceInfoDO;

import java.util.List;

public interface DeviceInfoService extends IService<DeviceInfoDO> {
    /**
     * 根据设备ID查询设备信息
     * @param deviceId
     * @return
     */
    DeviceInfoDO  getByDeviceId(String deviceId);
    List<DeviceInfoDO> listByDeviceIds(List<String> deviceIds);
}
