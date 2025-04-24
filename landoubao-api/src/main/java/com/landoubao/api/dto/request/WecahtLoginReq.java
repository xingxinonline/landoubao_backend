package com.landoubao.api.dto.request;

import com.alibaba.fastjson2.JSONObject;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class WecahtLoginReq {
    @NotEmpty(message = "code 不能为空")
    @Schema(description =  "微信登录code", required = true, example = "1234567890")
    private String code;

    @Schema(description =  "微信用户信息", required = true)
    private JSONObject userInfo;
}
