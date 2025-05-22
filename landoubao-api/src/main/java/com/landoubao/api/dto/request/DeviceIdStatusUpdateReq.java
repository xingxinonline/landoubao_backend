package com.landoubao.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class DeviceIdStatusUpdateReq {
    @NotEmpty(message = "设备ID不能为空")
    @Schema(description =  "设备ID", example = "DEV-001")
    private String deviceId;

    @Schema(description =  "设备在线状态：0-离线，1-在线", allowableValues = "0,1", example = "1")
    private Integer onlineStatus;

    @Schema(description =  "设备电量百分比", allowableValues = "0-100", example = "80")
    private Integer voltagePercentage;
}
