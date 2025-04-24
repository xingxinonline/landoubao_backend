package com.landoubao.api.dto.request;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class DeviceBindReq {

    @NotEmpty(message = "验证码不能为空")
    private String code;
}
