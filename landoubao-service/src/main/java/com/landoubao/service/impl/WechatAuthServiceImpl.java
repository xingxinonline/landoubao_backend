package com.landoubao.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.landoubao.common.config.WechatMiniProgramProperties;
import com.landoubao.common.enums.ResponseCodeEnum;
import com.landoubao.common.exception.BaseCoreException;
import com.landoubao.common.util.JwtUtil;
import com.landoubao.common.util.UserContextHolder;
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
            throw new BaseCoreException(ResponseCodeEnum.LOGIN_FAILED);
        }
        String openid = session.getString("openid");

        if (openid == null) {
            throw new BaseCoreException(ResponseCodeEnum.LOGIN_FAILED);
        }
        // 查询用户
        UserInfoDO user = userInfoService.getByWechatOpenid(openid);
        String token = null;
        if (user == null) {
            user = new UserInfoDO();
            user.setWechatOpenid(openid);
            user.setNickname(userInfoJson.getString("nickname"));
            user.setAvatarUrl(userInfoJson.getString("avatarUrl"));
            user.setCreateTime(LocalDateTime.now());
            userInfoService.save(user);
            // 生成 token 并缓存
            token = JwtUtil.generateToken(user.getId());
            redisService.saveUserToken(user.getId(), token);
        }else {
            String nickname = userInfoJson.getString("nickname");
            String avatarUrl = userInfoJson.getString("avatarUrl");
            boolean isUpdate = false;
            if (!Objects.equals(nickname, user.getNickname()) && StringUtils.isNotEmpty(nickname)){
                user.setNickname(nickname);
                isUpdate = true;
            }
            if (!Objects.equals(avatarUrl, user.getAvatarUrl()) && StringUtils.isNotEmpty(avatarUrl)){
                user.setAvatarUrl(avatarUrl);
                isUpdate = true;
            }
            if (isUpdate){
                userInfoService.updateById(user);
            }
            userInfoService.updateById(user);

            String userToken = redisService.getUserToken(user.getId());
            if (StringUtils.isNotEmpty(userToken)) {
                token = userToken;
            }else {
                token = JwtUtil.generateToken(user.getId());
                redisService.saveUserToken(user.getId(), token);
            }
        }
        return token;
    }

    @Override
    public void logout() {
        Long userId = UserContextHolder.getUserId();
        redisService.delUserToken(userId);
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
            throw new BaseCoreException(ResponseCodeEnum.LOGIN_FAILED);
        }
    }
}
