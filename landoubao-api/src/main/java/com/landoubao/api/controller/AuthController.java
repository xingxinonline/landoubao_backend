package com.landoubao.api.controller;

import com.alibaba.fastjson2.JSONObject;
import com.landoubao.api.dto.request.WecahtLoginReq;
import com.landoubao.api.dto.result.Result;
import com.landoubao.api.interceptor.JwtService;
import com.landoubao.dao.service.UserInfoService;
import com.landoubao.service.impl.WechatAuthService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Resource
    private WechatAuthService wechatAuthService;
    @Resource
    private UserInfoService userInfoService;
    @Resource
    private JwtService jwtService;

    @PostMapping("/login")
    public Result<String> login(@RequestBody WecahtLoginReq req) throws Exception {
        JSONObject userInfoJson = JSONObject.parseObject(JSONObject.toJSONString(req.getUserInfo()));
        String token = wechatAuthService.login(req.getCode(), userInfoJson);
        return Result.success(token);
    }
}
