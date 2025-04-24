package com.landoubao.api.biz;

import com.landoubao.api.dto.request.UserChatDailySummarySaveReq;

public interface UserChatSummaryBiz {
    /**
     * 获取验证码
     * @param req
     * @return
     */
    boolean save(UserChatDailySummarySaveReq req);
}
