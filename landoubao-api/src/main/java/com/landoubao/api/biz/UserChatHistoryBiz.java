package com.landoubao.api.biz;

import com.landoubao.api.dto.request.UserChatHistorySaveReq;

public interface UserChatHistoryBiz {
    /**
     * 保存对话历史
     * @param req
     * @return
     */
    boolean batchSave(UserChatHistorySaveReq req);
}
