package com.landoubao.api.dto.result;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "设备验证码传输对象")
public class DeviceCodeResp {
    private String code;
}
