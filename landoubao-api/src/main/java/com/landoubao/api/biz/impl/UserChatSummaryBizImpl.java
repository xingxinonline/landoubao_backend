package com.landoubao.api.biz.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.landoubao.api.biz.UserChatSummaryBiz;
import com.landoubao.api.dto.request.DeviceIdReq;
import com.landoubao.api.dto.request.UserChatDailySummarySaveReq;
import com.landoubao.api.dto.result.UserChatDailySummaryDTO;
import com.landoubao.common.enums.ResponseCodeEnum;
import com.landoubao.common.exception.BaseCoreException;
import com.landoubao.common.util.UserContextHolder;
import com.landoubao.dao.dataobject.DeviceInfoDO;
import com.landoubao.dao.dataobject.UserChatDailySummaryDO;
import com.landoubao.dao.service.DeviceInfoService;
import com.landoubao.dao.service.UserChatDailySummaryService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class UserChatSummaryBizImpl implements UserChatSummaryBiz {
    @Resource
    private UserChatDailySummaryService userChatDailySummaryService;

    @Resource
    private DeviceInfoService deviceInfoService;

    private final String DEFAULT_TITLE = "叮咚~这里有一封来自宝宝的信件，快来听听TA想 和爸爸妈妈说什么吧~";

    @Override
    public boolean save(UserChatDailySummarySaveReq req) {
        UserChatDailySummaryDO userChatDailySummaryDO = BeanUtil.copyProperties(req, UserChatDailySummaryDO.class);
        DeviceInfoDO byDeviceId = deviceInfoService.getByDeviceId(req.getDeviceId());
        if (byDeviceId == null) {
            throw new BaseCoreException(ResponseCodeEnum.DEVICE_IS_NOT_EXIST);
        }
        userChatDailySummaryDO.setUserId(byDeviceId.getUserId());
        userChatDailySummaryDO.setTitle(DEFAULT_TITLE);
        userChatDailySummaryDO.setSummaryContent(toUniTextFormat(req.getSummaryContent()));
        return userChatDailySummaryService.save(userChatDailySummaryDO);
    }

    @Override
    public UserChatDailySummaryDTO getLastOne(DeviceIdReq req) {
        LambdaQueryWrapper<UserChatDailySummaryDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(UserChatDailySummaryDO::getUserId, UserContextHolder.getUserId());
        lambdaQueryWrapper.eq(UserChatDailySummaryDO::getDeviceId, req.getDeviceId());
        lambdaQueryWrapper.orderByDesc(UserChatDailySummaryDO::getId);
        lambdaQueryWrapper.last("limit 1");
        UserChatDailySummaryDO userChatDailySummaryDO = userChatDailySummaryService.getOne(lambdaQueryWrapper);
        if (userChatDailySummaryDO != null) {
            return BeanUtil.copyProperties(userChatDailySummaryDO, UserChatDailySummaryDTO.class);
        }
        return null;
    }

    public static String toUniTextFormat(String input) {
        if (input == null) {
            return null;
        }
        return input
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace(" ", "&nbsp;")
                .replace("\t", "&nbsp;&nbsp;&nbsp;&nbsp;")
                .replace("\n", "<br/>")
                .replace("\u3000", "&emsp;");
    }
}
