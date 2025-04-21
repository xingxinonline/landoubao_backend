package com.landoubao.api.dto.request;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class DeviceIdReq {
    @NotEmpty(message = "设备ID不能为空")
    private String deviceId;
}
