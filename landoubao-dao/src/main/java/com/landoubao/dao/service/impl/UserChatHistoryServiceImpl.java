package com.landoubao.dao.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.landoubao.dao.dataobject.UserChatHistoryDO;
import com.landoubao.dao.mapper.UserChatHistoryMapper;
import com.landoubao.dao.service.UserChatHistoryService;
import org.springframework.stereotype.Service;

@Service
public class UserChatHistoryServiceImpl 
    extends ServiceImpl<UserChatHistoryMapper, UserChatHistoryDO>
    implements UserChatHistoryService {
    // 基础CRUD已通过MyBatis-Plus实现
}