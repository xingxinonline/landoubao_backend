package com.landoubao.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.landoubao.dao.dataobject.FeedbackDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface FeedbackMapper extends BaseMapper<FeedbackDO> {
    // 若有复杂 SQL，可在此定义额外方法
}
