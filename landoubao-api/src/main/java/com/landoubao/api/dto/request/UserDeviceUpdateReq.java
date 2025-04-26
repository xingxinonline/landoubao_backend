package com.landoubao.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
@Schema(description = "用户设备信息更新请求")
public class UserDeviceUpdateReq {
    @NotEmpty(message = "设备ID不能为空")
    @Schema(description =  "设备ID", example = "DEV12345")
    private String deviceId;

    @Schema(description =  "设备名称", example = "蓝豆包")
    private String deviceName;
}
