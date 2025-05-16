// common 模块中
package com.landoubao.common.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "wechat")
public class WechatMiniProgramProperties {
//    private String appid = "wxc75c6a5b6e553dc4";
//    private String secret = "3274f87802b1c3d22025668cfbaaf123";
    private String appid = "wxe241737531ca6c94";
    private String secret = "55c129eb1260703255ccedd990c7da0f";
    private String grantType = "authorization_code";
}
