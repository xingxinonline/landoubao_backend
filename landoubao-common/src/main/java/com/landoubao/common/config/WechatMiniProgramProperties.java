// common 模块中
package com.landoubao.common.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "wechat")
public class WechatMiniProgramProperties {
    private String appid = "wx14d2a818b2fbdb52";
    private String secret = "77c04032c70aab265c642e870d855131";
    private String grantType = "authorization_code";
}
