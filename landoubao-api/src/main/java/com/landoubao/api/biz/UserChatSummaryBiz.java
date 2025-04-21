package com.landoubao.api.biz;

import com.landoubao.api.dto.request.DeviceIdReq;

public interface UserChatSummaryBiz {
    /**
     * 获取验证码
     * @param req
     * @return
     */
    void save(DeviceIdReq req);
}
