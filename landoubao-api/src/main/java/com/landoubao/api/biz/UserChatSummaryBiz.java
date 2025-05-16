package com.landoubao.api.biz;

import com.landoubao.api.dto.request.DeviceIdReq;
import com.landoubao.api.dto.request.UserChatDailySummarySaveReq;
import com.landoubao.api.dto.result.UserChatDailySummaryDTO;

public interface UserChatSummaryBiz {
    /**
     * 获取验证码
     * @param req
     * @return
     */
    boolean save(UserChatDailySummarySaveReq req);

    /**
     * 获取成长报告
     * @return
     */
    UserChatDailySummaryDTO getLastOne(DeviceIdReq req);
}
