package com.landoubao.api.config;

import com.landoubao.api.interceptor.AuthInterceptor;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {
    /**
     * 允许匿名访问的静态资源路径列表
     */
    public static final String[] STATIC_WITHE_PATH_LIST = new String[]{
            "/",
            "/js/**",
            "/css/**",
            "/img/**",
            "/fonts/**",
            "/index.html",
            "/favicon.ico",
            "/doc.html",
            "/swagger-ui.html",
            "/webjars/**",
            "/swagger-resources/**",
            "/v3/**"
    };

    /**
     * 允许匿名访问的静态资源存放位置列表
     */
    public static final String[] STATIC_WITHE_LOCATION_LIST = new String[]{
            "classpath:/static/",
            "classpath:/public/",
            "classpath:/META-INF/resources/"
    };

    public static final String[] API_PATH_LIST = new String[]{
            "/auth/**",
            "/device/**",
            "/chatHistory/**",
            "/chat/**",
            "/user/**",
            "/adminWeb/**"
    };

    @Resource
    private AuthInterceptor authInterceptor;

    @PostConstruct
    public void init() {
        System.out.println("拦截器是否为 null: " + (authInterceptor == null));
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authInterceptor)
                .addPathPatterns(API_PATH_LIST)
                .excludePathPatterns(
                        "/wechatLogin", // 登录接口
                        "/getCode", //获取设备验证码
                        "/doc.html",             // Knife4j 文档页面
                        "/swagger-ui/**",       // Swagger UI 页面
                        "/v3/api-docs/**",      // Springdoc OpenAPI 数据接口
                        "/webjars/**",           // Swagger UI 静态资源
                        "/openApi/**"
                );
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        // 静态资源映射
        registry.addResourceHandler(STATIC_WITHE_PATH_LIST)
                .addResourceLocations(STATIC_WITHE_LOCATION_LIST)
                .setCachePeriod(0);
    }
}
