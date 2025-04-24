package com.landoubao.api.interceptor;

import com.landoubao.common.util.JwtUtil;
import com.landoubao.common.util.UserContextHolder;
import com.landoubao.service.impl.RedisService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    private static final Logger logger = LoggerFactory.getLogger(AuthInterceptor.class);

    @Resource
    private RedisService redisService;

    // 此方法会在 controller 方法执行前被调用
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = request.getHeader("Authorization");
        String uri = request.getRequestURI();

        logger.info("请求路径: {}, Token: {}", uri, token); // 添加日志输出

        // 放行登录请求
        if (uri.contains("/api/auth/wechatLogin") || uri.contains("doc.html")) {
            return true;
        }
        // 示例：简单判断 token 是否存在（你可以替换为 JWT 验证）
        if (token == null || token.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Unauthorized: Missing token");
            return false;
        }
        if (redisService.userTokenExists(token)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Unauthorized: Token 已过期");
            return false;
        }

        // TODO: 校验 token 是否有效，比如解析 JWT 或查数据库等
        Long userId = JwtUtil.parseToken(token);
        UserContextHolder.setUserId(userId);
        return true;
    }
}