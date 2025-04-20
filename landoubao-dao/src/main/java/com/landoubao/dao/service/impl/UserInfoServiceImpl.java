package com.landoubao.dao.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.landoubao.dao.dataobject.UserInfoDO;
import com.landoubao.dao.mapper.UserInfoMapper;
import com.landoubao.dao.service.UserInfoService;
import org.springframework.stereotype.Service;

@Service
public class UserInfoServiceImpl extends ServiceImpl<UserInfoMapper, UserInfoDO> implements UserInfoService {

    @Override
    public UserInfoDO getByWechatOpenid(String wechatOpenid) {
        LambdaQueryWrapper<UserInfoDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(UserInfoDO::getWechatOpenid, wechatOpenid);
        return this.getOne(lambdaQueryWrapper);
    }
}
