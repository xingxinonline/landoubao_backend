package com.landoubao.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class DeviceIdReq {
    @NotEmpty(message = "设备ID不能为空")
    @Schema(description =  "设备ID", example = "DEV12345")
    private String deviceId;
}
