package com.landoubao.api.biz;

import com.landoubao.api.dto.request.*;
import com.landoubao.api.dto.result.DeviceCodeResp;
import com.landoubao.api.dto.result.DeviceInfoDTO;
import com.landoubao.api.dto.result.PageInfo;

import java.util.List;

public interface DeviceBiz {
    /**
     * 获取验证码
     * @param req
     * @return
     */
    DeviceCodeResp getCode(DeviceIdReq req);

    /**
     * 绑定设备
     * @param req
     */
    Boolean bindByCode(DeviceCodeBindReq req);

    /**
     * 解绑设备
     * @param req
     * @return
     */
    Boolean unbind(DeviceIdReq req);

    /**
     * 已绑定设备列表
     * @return
     */
    List<DeviceInfoDTO> bindList();

    /**
     * 设备详情
     * @param req
     * @return
     */
    DeviceInfoDTO detail(DeviceIdReq req);

    /**
     * 设备状态更新
     * @param req
     * @return
     */
    Boolean statusUpdate(DeviceIdStatusUpdateReq req);

    /**
     * 保存设备信息
     * @param req
     * @return
     */
    Boolean save(DeviceSaveReq req);

    /**
     * 更新用户设备信息
     * @param req
     * @return
     */
    Boolean updateUserDeviceInfo(UserDeviceUpdateReq req);

    /**
     * 绑定设备
     * @param req
     */
    Boolean bindByDeviceId(DeviceBindReq req);

    /**
     * 小程序保存设备
     * @param req
     */
    void saveBaseInfo(DeviceBindReq req);

    /**
     * 分页查询设备列表
     * @return
     */
    PageInfo<DeviceInfoDTO> page(DevicePageReq req);
}
