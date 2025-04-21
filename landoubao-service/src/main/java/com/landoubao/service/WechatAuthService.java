package com.landoubao.service;

import com.alibaba.fastjson2.JSONObject;

public interface WechatAuthService {

    String login(String code, JSONObject userInfoJson);

    JSONObject getSessionInfo(String code);
}
