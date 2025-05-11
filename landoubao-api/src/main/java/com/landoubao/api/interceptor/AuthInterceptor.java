package com.landoubao.api.interceptor;

import com.landoubao.common.util.JwtUtil;
import com.landoubao.common.util.UserContextHolder;
import com.landoubao.service.impl.RedisService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Objects;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    private static final Logger logger = LoggerFactory.getLogger(AuthInterceptor.class);

    @Resource
    private RedisService redisService;

    private static final String TOKEN_PREFIX = "Bearer ";

    // 此方法会在 controller 方法执行前被调用
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = request.getHeader("Authorization");
        String uri = request.getRequestURI();

        logger.info("请求路径: {}, Token: {}", uri, token); // 添加日志输出

        // 放行登录请求
        if (uri.contains("wechatLogin") || uri.contains("doc.html")) {
            return true;
        }
        // 示例：简单判断 token 是否存在（你可以替换为 JWT 验证）
        if (token == null || token.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Unauthorized: Missing token");
            return false;
        }
        token = token.replace(TOKEN_PREFIX, "");
        Long userId;
        try {
            userId = JwtUtil.parseToken(token);
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Unauthorized: Token parse failed");
            return false;
        }

        UserContextHolder.setUserId(userId);
        String userToken = redisService.getUserToken(userId);
        if (StringUtils.isEmpty(userToken) || !Objects.equals(token, userToken)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Unauthorized: Token invalid");
            return false;
        }
        return true;
    }
}