package com.landoubao.api.biz;

import com.landoubao.api.dto.request.DeviceBindReq;
import com.landoubao.api.dto.request.DeviceIdReq;
import com.landoubao.api.dto.request.DeviceIdStatusUpdateReq;
import com.landoubao.api.dto.request.DeviceSaveReq;
import com.landoubao.api.dto.result.DeviceCodeResp;
import com.landoubao.api.dto.result.DeviceInfoDTO;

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
    Boolean bind(DeviceBindReq req);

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
}
