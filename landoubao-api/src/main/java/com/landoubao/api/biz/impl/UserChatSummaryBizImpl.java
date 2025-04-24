package com.landoubao.api.biz.impl;

import cn.hutool.core.bean.BeanUtil;
import com.landoubao.api.biz.UserChatSummaryBiz;
import com.landoubao.api.dto.request.UserChatDailySummarySaveReq;
import com.landoubao.dao.dataobject.UserChatDailySummaryDO;
import com.landoubao.dao.service.UserChatDailySummaryService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class UserChatSummaryBizImpl implements UserChatSummaryBiz {
    @Resource
    private UserChatDailySummaryService userChatDailySummaryService;
    @Override
    public boolean save(UserChatDailySummarySaveReq req) {
        UserChatDailySummaryDO userChatDailySummaryDO = BeanUtil.copyProperties(req, UserChatDailySummaryDO.class);
        return userChatDailySummaryService.save(userChatDailySummaryDO);
    }
}
