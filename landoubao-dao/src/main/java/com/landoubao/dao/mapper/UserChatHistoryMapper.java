package com.landoubao.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.landoubao.dao.dataobject.UserChatHistoryDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserChatHistoryMapper extends BaseMapper<UserChatHistoryDO> {
}