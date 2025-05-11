package com.landoubao.service;

import com.alibaba.fastjson2.JSONObject;

public interface WechatAuthService {
    /**
     * 登录
     * @param code
     * @param userInfoJson
     * @return
     */
    String login(String code, JSONObject userInfoJson);

    /**
     * 登出
     */
    void logout();

    JSONObject getSessionInfo(String code);
}
