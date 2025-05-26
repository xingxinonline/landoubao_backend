package com.landoubao.api.controller;

import com.landoubao.api.biz.DeviceBiz;
import com.landoubao.api.dto.request.*;
import com.landoubao.api.dto.result.DeviceCodeResp;
import com.landoubao.api.dto.result.DeviceInfoDTO;
import com.landoubao.api.dto.result.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/device")
@Tag(name ="小程序-设备相关")
public class DeviceController {

    @Resource
    private DeviceBiz deviceBiz;

    @PostMapping("/getCode")
    @Operation(summary = "大模型后台-获取验证码")
    public Result<DeviceCodeResp> getCode(@Validated @RequestBody DeviceIdReq req) {
        return Result.success(deviceBiz.getCode(req));
    }

    @PostMapping("/statusUpdate")
    @Operation(summary = "大模型后台-设备状态更新")
    public Result<Boolean> statusUpdate(@Validated @RequestBody DeviceIdStatusUpdateReq req) {
        return Result.success(deviceBiz.statusUpdate(req));
    }

    @PostMapping("/save")
    @Operation(summary = "大模型后台-保存设备信息")
    public Result<Boolean> save(@Validated @RequestBody DeviceSaveReq req) {
        return Result.success(deviceBiz.save(req));
    }

    @PostMapping("/detail")
    @Operation(summary = "大模型后台-设备详情")
    public Result<DeviceInfoDTO> detail(@Validated @RequestBody DeviceIdReq req) {
        return Result.success(deviceBiz.detail(req));
    }

    @PostMapping("/bindByCode")
    @Operation(summary = "绑定设备-验证码")
    public Result<Void> bindByCode(@Validated @RequestBody DeviceCodeBindReq req) {
        deviceBiz.bindByCode(req);
        return Result.success();
    }

    @PostMapping("/bindByDeviceId")
    @Operation(summary = "绑定设备-设备ID")
    public Result<Void> bindByDeviceId(@Validated @RequestBody DeviceBindReq req) {
        deviceBiz.bindByDeviceId(req);
        return Result.success();
    }

    @PostMapping("/saveBaseInfo")
    @Operation(summary = "小程序-保存设备")
    public Result<Void> saveBaseInfo(@Validated @RequestBody DeviceBindReq req) {
        deviceBiz.saveBaseInfo(req);
        return Result.success();
    }

    @PostMapping("/unbind")
    @Operation(summary = "解绑设备")
    public Result<Boolean> unbind(@Validated @RequestBody DeviceIdReq req) {
        return Result.success(deviceBiz.unbind(req));
    }

    @PostMapping("/updateUserDeviceInfo")
    @Operation(summary = "更新用户设备心信息")
    public Result<Boolean> updateUserDeviceInfo(@Validated @RequestBody UserDeviceUpdateReq req) {
        return Result.success(deviceBiz.updateUserDeviceInfo(req));
    }

    @PostMapping("/bindList")
    @Operation(summary = "已绑定设备列表")
    public Result<List<DeviceInfoDTO>> bindList() {
        return Result.success(deviceBiz.bindList());
    }
}
