package com.landoubao.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class DeviceCodeBindReq {

    @NotEmpty(message = "验证码不能为空")
    @Schema(description =  "验证码", required = true, example = "123456")
    private String code;
}
