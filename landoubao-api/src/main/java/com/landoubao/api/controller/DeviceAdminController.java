package com.landoubao.api.controller;

import com.landoubao.api.biz.DeviceBiz;
import com.landoubao.api.dto.request.*;
import com.landoubao.api.dto.result.DeviceInfoDTO;
import com.landoubao.api.dto.result.PageInfo;
import com.landoubao.api.dto.result.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/adminWeb/device")
@Tag(name ="管理后台-设备相关")
public class DeviceAdminController {

    @Resource
    private DeviceBiz deviceBiz;

    @PostMapping("/page")
    @Operation(summary = "设备列表")
    public Result<PageInfo<DeviceInfoDTO>> page(@RequestBody DevicePageReq req) {
        return Result.success(deviceBiz.page(req));
    }
}
