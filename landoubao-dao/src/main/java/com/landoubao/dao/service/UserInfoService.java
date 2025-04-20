package com.landoubao.dao.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.landoubao.dao.dataobject.UserInfoDO;

public interface UserInfoService extends IService<UserInfoDO> {

    /**
     * 根据微信 OpenID 查询用户信息
     */
    UserInfoDO getByWechatOpenid(String wechatOpenid);
}
