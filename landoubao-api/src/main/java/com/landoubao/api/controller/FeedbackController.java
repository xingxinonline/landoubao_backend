package com.landoubao.api.controller;

import cn.hutool.core.bean.BeanUtil;
import com.landoubao.api.dto.request.FeedbackSaveReq;
import com.landoubao.api.dto.result.Result;
import com.landoubao.common.util.UserContextHolder;
import com.landoubao.dao.dataobject.FeedbackDO;
import com.landoubao.dao.service.FeedbackService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/feedback")
@Tag(name = "用户反馈相关")
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    @PostMapping("/save")
    @Operation(summary = "小程序-新增用户反馈")
    public Result<Void> addFeedback(@RequestBody FeedbackSaveReq req) {
        FeedbackDO feedbackDO = BeanUtil.copyProperties(req, FeedbackDO.class);
        feedbackDO.setSubmitUserId(UserContextHolder.getUserId());
        feedbackDO.setCreateBy(String.valueOf(UserContextHolder.getUserId()));
        feedbackService.save(feedbackDO);
        return Result.success();
    }
}
