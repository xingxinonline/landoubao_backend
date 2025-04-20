package com.landoubao.api.dto.request;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class WecahtLoginReq {
    @NotEmpty(message = "code 不能为空")
    private String code;
    private String userInfo;
}
