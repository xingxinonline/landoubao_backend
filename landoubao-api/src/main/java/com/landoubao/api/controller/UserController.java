package com.landoubao.api.controller;

import cn.hutool.core.bean.BeanUtil;
import com.landoubao.api.dto.result.Result;
import com.landoubao.api.dto.result.UserInfoDTO;
import com.landoubao.common.util.UserContextHolder;
import com.landoubao.dao.dataobject.UserInfoDO;
import com.landoubao.dao.service.UserInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
@Tag(name = "用户相关")
public class UserController {

    @Resource
    private UserInfoService userInfoService;

    @PostMapping("/info")
    @Operation(summary = "用户详情")
    public Result<UserInfoDTO> info() {
        Long userId = UserContextHolder.getUserId();
        UserInfoDO byId = userInfoService.getById(userId);
        return Result.success(BeanUtil.copyProperties(byId, UserInfoDTO.class));
    }
}
