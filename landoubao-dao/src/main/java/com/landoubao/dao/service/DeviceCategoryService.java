package com.landoubao.dao.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.landoubao.dao.dataobject.DeviceCategoryDO;

public interface DeviceCategoryService extends IService<DeviceCategoryDO> {
    /**
     * 根据设备类型获取设备分类
     * @param deviceType
     * @return
     */
    DeviceCategoryDO getByDeviceType(Integer deviceType);
}