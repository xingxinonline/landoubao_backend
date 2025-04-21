package com.landoubao.dao.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.landoubao.dao.dataobject.DeviceInfoDO;
import com.landoubao.dao.mapper.DeviceInfoMapper;
import com.landoubao.dao.service.DeviceInfoService;
import org.springframework.stereotype.Service;

@Service
public class DeviceInfoServiceImpl extends ServiceImpl<DeviceInfoMapper, DeviceInfoDO> implements DeviceInfoService {

}
