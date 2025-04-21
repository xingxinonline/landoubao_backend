package com.landoubao.api.controller;

import com.landoubao.api.biz.DeviceBiz;
import com.landoubao.api.dto.request.DeviceBindReq;
import com.landoubao.api.dto.request.DeviceIdReq;
import com.landoubao.api.dto.request.DeviceIdStatusUpdateReq;
import com.landoubao.api.dto.result.DeviceCodeResp;
import com.landoubao.api.dto.result.DeviceInfoDTO;
import com.landoubao.api.dto.result.Result;
import io.swagger.annotations.ApiOperation;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/device")
public class DeviceController {

    @Resource
    private DeviceBiz deviceBiz;

    @PostMapping("/getCode")
    @ApiOperation(value = "获取验证码")
    public Result<DeviceCodeResp> getCode(@RequestBody DeviceIdReq req) {
        return Result.success(deviceBiz.getCode(req));
    }

    @PostMapping("/bind")
    @ApiOperation(value = "绑定设备")
    public Result<Void> bind(@RequestBody DeviceBindReq req) {
        deviceBiz.bind(req);
        return Result.success();
    }

    @PostMapping("/unbind")
    @ApiOperation(value = "解绑设备")
    public Result<DeviceCodeResp> unbind(@RequestBody DeviceIdReq req) {
        return Result.success(deviceBiz.unbind(req));
    }

    @PostMapping("/detail")
    @ApiOperation(value = "设备详情")
    public Result<DeviceInfoDTO> detail(@RequestBody DeviceIdReq req) {
        return Result.success(deviceBiz.detail(req));
    }

    @PostMapping("/statusUpdate")
    @ApiOperation(value = "设备状态更新")
    public Result<DeviceInfoDTO> statusUpdate(@RequestBody DeviceIdStatusUpdateReq req) {
        return Result.success(deviceBiz.statusUpdate(req));
    }

    @PostMapping("/bindList")
    @ApiOperation(value = "已绑定设备列表")
    public Result<List<DeviceInfoDTO>> bindList() {
        return Result.success(deviceBiz.bindList());
    }
}
