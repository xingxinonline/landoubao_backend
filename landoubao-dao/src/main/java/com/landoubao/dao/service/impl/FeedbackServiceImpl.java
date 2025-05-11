package com.landoubao.dao.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.landoubao.dao.dataobject.FeedbackDO;
import com.landoubao.dao.mapper.FeedbackMapper;
import com.landoubao.dao.service.FeedbackService;
import org.springframework.stereotype.Service;

@Service
public class FeedbackServiceImpl extends ServiceImpl<FeedbackMapper, FeedbackDO> implements FeedbackService {
}
