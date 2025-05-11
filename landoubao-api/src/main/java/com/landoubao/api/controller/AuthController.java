package com.landoubao.api.controller;

import com.alibaba.fastjson2.JSONObject;
import com.landoubao.api.dto.request.WecahtLoginReq;
import com.landoubao.api.dto.result.AuthTokenResp;
import com.landoubao.api.dto.result.Result;
import com.landoubao.service.WechatAuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@Tag(name = "登录鉴权相关")
public class AuthController {

    @Resource
    private WechatAuthService wechatAuthService;

    @PostMapping("/wechatLogin")
    @Operation(summary = "微信-登录")
    public Result<AuthTokenResp> wechatLogin(@Validated @RequestBody WecahtLoginReq req) {
        JSONObject userInfoJson = JSONObject.parseObject(JSONObject.toJSONString(req.getUserInfo()));
        String token = wechatAuthService.login(req.getCode(), userInfoJson);
        AuthTokenResp authTokenResp = new AuthTokenResp();
        authTokenResp.setToken(token);
        return Result.success(authTokenResp);
    }

    @PostMapping("/wechatLogout")
    @Operation(summary = "微信-退出登录")
    public Result<Void> wechatLogout() {
        wechatAuthService.logout();
        return Result.success();
    }
}
