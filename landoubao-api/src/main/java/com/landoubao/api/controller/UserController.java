package com.landoubao.api.controller;

import cn.hutool.core.bean.BeanUtil;
import com.landoubao.api.dto.request.UserInfoSaveReq;
import com.landoubao.api.dto.result.Result;
import com.landoubao.api.dto.result.UserInfoDTO;
import com.landoubao.common.util.UserContextHolder;
import com.landoubao.dao.dataobject.UserInfoDO;
import com.landoubao.dao.service.UserInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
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

    @PostMapping("/saveUserInfo")
    @Operation(summary = "保存用户信息")
    public Result<UserInfoDTO> saveUserInfo(@RequestBody UserInfoSaveReq req) {
        Long userId = UserContextHolder.getUserId();
        UserInfoDO updateUserInfo = new UserInfoDO();
        updateUserInfo.setId(userId);
        boolean isUpdate = false;
        if (StringUtils.isNotEmpty(req.getNickname())) {
            updateUserInfo.setNickname(req.getNickname());
            isUpdate =  true;
        }
        if (req.getGender() != null) {
            updateUserInfo.setGender(req.getGender());
            isUpdate =  true;
        }
        if (req.getBirthday() != null) {
            updateUserInfo.setBirthday(req.getBirthday());
            isUpdate =  true;
        }
        if (isUpdate) {
            userInfoService.updateById(updateUserInfo);
        }
        return Result.success(BeanUtil.copyProperties(userInfoService.getById(userId), UserInfoDTO.class));
    }
}
