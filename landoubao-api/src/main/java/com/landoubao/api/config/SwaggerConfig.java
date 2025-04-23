package com.landoubao.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Knife4j配置
 * 
 * @author jie
 */
@Configuration
public class SwaggerConfig {
    /**
     * API标题
     */
    private static final String API_TITLE = "蓝豆包的API";
    /**
     * API版本
     */
    private static final String API_VERSION = "1.0.0";
    /**
     * API描述
     */
    private static final String API_DESCRIPTION = "Knife4j集成springdoc-openapi示例";
    /**
     * 服务条款URL
     */
    private static final String TERMS_OF_SERVICE_URL = "https://api.landoubao.com";
    /**
     * 许可证名称
     */
    private static final String LICENSE_NAME = "Apache 2.0";
    /**
     * 许可证URL
     */
    private static final String LICENSE_URL = "https://landoubao.com";

    @Bean
    public OpenAPI createCustomOpenApi() {
        return new OpenAPI()
        .info(new Info()
              .title(API_TITLE)
              .version(API_VERSION)
              .description(API_DESCRIPTION)
              .termsOfService(TERMS_OF_SERVICE_URL)
              .license(new License().name(LICENSE_NAME)
                       .url(LICENSE_URL)));
    }
}