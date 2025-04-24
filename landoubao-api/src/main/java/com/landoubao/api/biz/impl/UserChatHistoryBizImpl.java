package com.landoubao.api.biz.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.landoubao.api.biz.UserChatHistoryBiz;
import com.landoubao.api.dto.request.ChatHistoryDTO;
import com.landoubao.api.dto.request.UserChatHistorySaveReq;
import com.landoubao.dao.dataobject.UserChatHistoryDO;
import com.landoubao.dao.dataobject.UserDeviceBindDO;
import com.landoubao.dao.service.UserChatHistoryService;
import com.landoubao.dao.service.UserDeviceBindService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
public class UserChatHistoryBizImpl implements UserChatHistoryBiz {

    @Resource
    private UserChatHistoryService userChatHistoryService;
    
    @Resource
    private UserDeviceBindService userDeviceBindService;

    @Override
    public boolean batchSave(UserChatHistorySaveReq req) {
        if (CollectionUtil.isEmpty(req.getChatHistoryList())) {
            return false;
        }
        List<String> deviceIds = req.getChatHistoryList().stream().map(ChatHistoryDTO::getDeviceId).distinct().toList();
        LambdaQueryWrapper<UserDeviceBindDO> userDeviceBindDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        userDeviceBindDOLambdaQueryWrapper.in(UserDeviceBindDO::getDeviceId, deviceIds);
        List<UserDeviceBindDO> userDeviceBindDOList = userDeviceBindService.list(userDeviceBindDOLambdaQueryWrapper);
        if (CollectionUtil.isEmpty(userDeviceBindDOList)) {
            return false;
        }
        Map<String, Long> userIdMap = userDeviceBindDOList.stream().collect(Collectors.toMap(UserDeviceBindDO::getDeviceId, UserDeviceBindDO::getUserId, (k1, k2) -> k1));
        List<UserChatHistoryDO> userChatHistoryDOList = BeanUtil.copyToList(req.getChatHistoryList(), UserChatHistoryDO.class);
        for (UserChatHistoryDO userChatHistoryDO : userChatHistoryDOList) {
            userChatHistoryDO.setUserId(userIdMap.get(userChatHistoryDO.getDeviceId()));
        }
        userChatHistoryService.saveBatch(userChatHistoryDOList);
        return true;
    }
}
