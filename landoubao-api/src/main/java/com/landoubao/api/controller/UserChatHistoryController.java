package com.landoubao.api.controller;

import com.landoubao.api.biz.UserChatHistoryBiz;
import com.landoubao.api.dto.request.UserChatHistorySaveReq;
import com.landoubao.api.dto.result.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chatHistory")
@Tag(name = "对话历史相关")
public class UserChatHistoryController {
    @Resource
    private UserChatHistoryBiz userChatHistoryBiz;

    @PostMapping("/batchSave")
    @Operation(summary = "大模型后台-批量保存对话历史")
    public Result<Boolean> batchSave(@Validated @RequestBody UserChatHistorySaveReq req) {
        return Result.success(userChatHistoryBiz.batchSave(req));
    }
}
