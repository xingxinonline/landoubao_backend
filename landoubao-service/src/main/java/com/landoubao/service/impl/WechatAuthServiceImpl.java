package com.landoubao.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.landoubao.common.config.WechatMiniProgramProperties;
import com.landoubao.common.util.JwtUtil;
import com.landoubao.dao.dataobject.UserInfoDO;
import com.landoubao.dao.service.UserInfoService;
import com.landoubao.service.WechatAuthService;
import jakarta.annotation.Resource;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Objects;

@Service
public class WechatAuthServiceImpl implements WechatAuthService {

    @Resource
    private WechatMiniProgramProperties properties;
    @Resource
    private RedisService redisService;
    @Resource
    private UserInfoService userInfoService;
    @Resource
    private final OkHttpClient httpClient = new OkHttpClient();

    @Override
    public String login(String code, JSONObject userInfoJson){
        JSONObject session = null;
        try {
            session = getSessionInfo(code);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        String openid = session.getString("openid");

        if (openid == null) {
            throw new RuntimeException("获取openid失败：" + session.toJSONString());
        }

        // 查询用户
        UserInfoDO user = userInfoService.getByWechatOpenid(openid);
        if (user == null) {
            user = new UserInfoDO();
            user.setWechatOpenid(openid);
            user.setNickname(userInfoJson.getString("nickname"));
            user.setAvatarUrl(userInfoJson.getString("avatarUrl"));
            user.setCreateTime(LocalDateTime.now());
            userInfoService.save(user);
        }else if (!Objects.equals(userInfoJson.getString("nickname"), user.getNickname()) || !Objects.equals(userInfoJson.getString("avatarUrl"), user.getAvatarUrl())){
            user.setNickname(userInfoJson.getString("nickname"));
            user.setAvatarUrl(userInfoJson.getString("avatarUrl"));
            userInfoService.updateById(user);
        }
        // 生成 token 并缓存
        String token = JwtUtil.generateToken(user.getId());
        redisService.saveUserToken(token);
        return token;
    }

    @Override
    public JSONObject getSessionInfo(String code){
        String url = String.format(
                "https://api.weixin.qq.com/sns/jscode2session?appid=%s&secret=%s&js_code=%s&grant_type=%s",
                properties.getAppid(), properties.getSecret(), code, properties.getGrantType()
        );

        Request request = new Request.Builder().url(url).get().build();
        Response response;
        try {
            response = httpClient.newCall(request).execute();
            return JSONObject.parseObject(response.body().string());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
