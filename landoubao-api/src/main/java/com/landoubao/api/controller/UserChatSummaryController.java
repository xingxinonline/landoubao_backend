package com.landoubao.api.controller;

import com.landoubao.api.biz.UserChatSummaryBiz;
import com.landoubao.api.dto.request.DeviceIdReq;
import com.landoubao.api.dto.request.UserChatDailySummarySaveReq;
import com.landoubao.api.dto.result.Result;
import com.landoubao.api.dto.result.UserChatDailySummaryDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chat/summary")
@Tag(name ="小程序-对话总结相关")
public class UserChatSummaryController {

    @Resource
    private UserChatSummaryBiz userChatSummaryBiz;

    @PostMapping("/save")
    @Operation(summary = "大模型后台-保存成长报告")
    public Result<Boolean> save(@Validated @RequestBody UserChatDailySummarySaveReq req){
        return Result.success(userChatSummaryBiz.save(req));
    }

    @PostMapping("/getLastOne")
    @Operation(summary = "小程序-获取最新成长报告")
    public Result<UserChatDailySummaryDTO> getLastOne(@RequestBody DeviceIdReq req){
        return Result.success(userChatSummaryBiz.getLastOne(req));
    }
}
