package com.landoubao.api.controller;

import com.landoubao.api.dto.result.Result;
import com.landoubao.api.dto.result.UserProtocolResp;
import constant.RedisConstant;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/openApi")
@Tag(name = "开放接口")
public class OpenApiController {

    @Resource
    private StringRedisTemplate stringRedisTemplate;

    @GetMapping("/getPrivacy")
    @Operation(summary = "小程序-获取隐私协议")
    public Result<UserProtocolResp> getPrivacy() {
        UserProtocolResp userProtocolResp = new UserProtocolResp();
        userProtocolResp.setPrivacy(stringRedisTemplate.opsForValue().get(RedisConstant.USER_PRIVACY_KEY));
        userProtocolResp.setUserProtocol(stringRedisTemplate.opsForValue().get(RedisConstant.USER_PROTOCOL_KEY));
        userProtocolResp.setUsageInstructions(stringRedisTemplate.opsForValue().get(RedisConstant.USAGE_INSTRUCTIONS_KEY));
        return Result.success(userProtocolResp);
    }
}
