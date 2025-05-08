package com.landoubao.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class DeviceBindReq {

    @NotEmpty(message = "设备ID不能为空")
    @Schema(description =  "设备ID", required = true, example = "123456")
    private String deviceId;
}
