package com.landoubao.api.dto.result;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "设备验证码传输对象")
public class DeviceCodeResp {
    @Schema(description = "设备验证码", example = "123456")
    private String code;
}
