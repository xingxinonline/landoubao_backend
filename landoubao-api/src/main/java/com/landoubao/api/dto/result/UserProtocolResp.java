package com.landoubao.api.dto.result;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "设备验证码传输对象")
public class UserProtocolResp {
    @Schema(description = "用户协议")
    private String userProtocol;
    @Schema(description = "隐私协议")
    private String privacy;
    @Schema(description = "使用说明")
    private String usageInstructions;
}
