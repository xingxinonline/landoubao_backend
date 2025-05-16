package com.landoubao.api.biz.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.landoubao.api.biz.UserChatSummaryBiz;
import com.landoubao.api.dto.request.DeviceIdReq;
import com.landoubao.api.dto.request.UserChatDailySummarySaveReq;
import com.landoubao.api.dto.result.UserChatDailySummaryDTO;
import com.landoubao.common.util.UserContextHolder;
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

    @Override
    public UserChatDailySummaryDTO getLastOne(DeviceIdReq req) {
        LambdaQueryWrapper<UserChatDailySummaryDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(UserChatDailySummaryDO::getUserId, UserContextHolder.getUserId());
        lambdaQueryWrapper.eq(UserChatDailySummaryDO::getDeviceId, req.getDeviceId());
        lambdaQueryWrapper.orderByDesc(UserChatDailySummaryDO::getId);
        UserChatDailySummaryDO userChatDailySummaryDO = userChatDailySummaryService.getOne(lambdaQueryWrapper);
        if (userChatDailySummaryDO != null) {
            return BeanUtil.copyProperties(userChatDailySummaryDO, UserChatDailySummaryDTO.class);
        }
        return new UserChatDailySummaryDTO();
    }
}
