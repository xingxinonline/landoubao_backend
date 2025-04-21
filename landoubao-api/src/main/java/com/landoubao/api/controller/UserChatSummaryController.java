package com.landoubao.api.controller;

import com.landoubao.api.biz.UserChatSummaryBiz;
import com.landoubao.api.dto.request.UserChatDailySummarySaveReq;
import com.landoubao.api.dto.result.Result;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat/summary")
public class UserChatSummaryController {

    @Resource
    private UserChatSummaryBiz userChatSummaryBiz;

    @PostMapping("/save")
    public Result<Void> login(@RequestBody UserChatDailySummarySaveReq req){
        return Result.success();
    }
}
