package com.landoubao.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.landoubao.common.config.WechatMiniProgramProperties;
import com.landoubao.dao.dataobject.UserInfoDO;
import com.landoubao.dao.service.UserInfoService;
import jakarta.annotation.Resource;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class WechatAuthService {

    @Resource
    private WechatMiniProgramProperties properties;
    @Resource
    private RedisService redisService;
    @Resource
    private UserInfoService userInfoService;

    private final OkHttpClient httpClient = new OkHttpClient();

    public String login(String code, JSONObject userInfoJson) throws IOException {
        JSONObject session = getSessionInfo(code);
        String openid = session.getString("openid");

        if (openid == null) {
            throw new RuntimeException("获取openid失败：" + session.toJSONString());
        }

        // 查询用户
        UserInfoDO user = userInfoService.getByWechatOpenid(openid);
        if (user == null) {
            user = new UserInfoDO();
            user.setWechatOpenid(openid);
            user.setNickname(userInfoJson.getString("nickName"));
            user.setAvatarUrl(userInfoJson.getString("avatarUrl"));
            user.setCreateTime(LocalDateTime.now());
            userInfoService.save(user);
        }

        // 生成 token 并缓存
        String token = UUID.randomUUID().toString();
        return token;
    }

    public JSONObject getSessionInfo(String code) throws IOException {
        String url = String.format(
                "https://api.weixin.qq.com/sns/jscode2session?appid=%s&secret=%s&js_code=%s&grant_type=%s",
                properties.getAppid(), properties.getSecret(), code, properties.getGrantType()
        );

        Request request = new Request.Builder().url(url).get().build();
        Response response = httpClient.newCall(request).execute();
        return JSONObject.parseObject(response.body().string());
    }
}
