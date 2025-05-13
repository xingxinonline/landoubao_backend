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
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Objects;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    private static final Logger logger = LoggerFactory.getLogger(AuthInterceptor.class);

    @Resource
    private RedisService redisService;

    private static final String TOKEN_PREFIX = "Bearer ";

    // 此方法会在 controller 方法执行前被调用
//    @Override
//    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
//        String token = request.getHeader("Authorization");
//        String uri = request.getRequestURI();
//
//        logger.info("请求路径: {}, Token: {}", uri, token); // 添加日志输出
//
//        // 放行登录请求
//        if (uri.contains("wechatLogin") || uri.contains("doc.html")) {
//            return true;
//        }
//        // 示例：简单判断 token 是否存在（你可以替换为 JWT 验证）
//        if (token == null || token.isEmpty()) {
//            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//            response.getWriter().write("Unauthorized: Missing token");
//            return false;
//        }
//        token = token.replace(TOKEN_PREFIX, "");
//        Long userId;
//        try {
//            userId = JwtUtil.parseToken(token);
//        } catch (Exception e) {
//            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//            response.getWriter().write("Unauthorized: Token parse failed");
//            return false;
//        }
//        String userToken = redisService.getUserToken(userId);
//        if (StringUtils.isEmpty(userToken) || !Objects.equals(token, userToken)) {
//            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//            response.getWriter().write("Unauthorized: Token invalid");
//            return false;
//        }
//        UserContextHolder.setUserId(userId);
//        return true;
//    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 为了能多次读取请求体，包装 request
        // 注意: 如果其他 Filter/Interceptor 已经包装了它，这里可能需要判断
        ContentCachingRequestWrapper requestWrapper;
        if (request instanceof ContentCachingRequestWrapper) {
            requestWrapper = (ContentCachingRequestWrapper) request;
        } else {
            requestWrapper = new ContentCachingRequestWrapper(request);
        }

        // 为了能缓存响应体，包装 response
        ContentCachingResponseWrapper responseWrapper;
        if (response instanceof ContentCachingResponseWrapper) {
            responseWrapper = (ContentCachingResponseWrapper) response;
        } else {
            responseWrapper = new ContentCachingResponseWrapper(response);
        }


        String token = requestWrapper.getHeader("Authorization");
        String uri = requestWrapper.getRequestURI();

        // 记录请求参数
        logRequest(requestWrapper, uri, token);

        // 放行登录请求和 Swagger 文档
        if (uri.contains("wechatLogin") || uri.contains("doc.html") || uri.startsWith("/swagger-ui") || uri.startsWith("/v3/api-docs")) {
            // 对于这些直接放行的请求，仍然需要确保响应能被正确写回
            // 但我们不需要在 afterCompletion 中特意为它们记录响应体
            // Spring MVC 会处理 ContentCachingResponseWrapper 的内容写回
            return true;
        }

        if (token == null || token.isEmpty()) {
            logger.warn("Unauthorized: Missing token for URI: {}", uri);
            responseWrapper.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            responseWrapper.getWriter().write("Unauthorized: Missing token");
            // 因为我们已经写入了响应，所以需要手动将缓存内容复制到实际响应流
            // 并且因为请求被拦截，afterCompletion 可能不会以预期方式执行，所以在这里处理
            responseWrapper.copyBodyToResponse();
            return false;
        }
        token = token.replace(TOKEN_PREFIX, "");
        Long userId;
        try {
            userId = JwtUtil.parseToken(token); // 使用你的 JwtUtil 实现
        } catch (Exception e) {
            logger.warn("Unauthorized: Token parse failed for token: {}, URI: {}. Error: {}", token, uri, e.getMessage());
            responseWrapper.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            responseWrapper.getWriter().write("Unauthorized: Token parse failed");
            responseWrapper.copyBodyToResponse();
            return false;
        }

        String userToken = redisService.getUserToken(userId);
        if (StringUtils.isEmpty(userToken) || !Objects.equals(token, userToken)) {
            logger.warn("Unauthorized: Token invalid or expired for userId: {}, token: {}, storedToken: {}, URI: {}", userId, token, userToken, uri);
            responseWrapper.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            responseWrapper.getWriter().write("Unauthorized: Token invalid");
            responseWrapper.copyBodyToResponse();
            return false;
        }

        UserContextHolder.setUserId(userId); // 假设 UserContextHolder 存在
        // 注意：这里返回 true，控制权会传给下一个拦截器或处理器
        // 真正的请求处理发生在 Controller 中，响应体也将在那里生成
        // 我们传递的是包装后的 request 和 response
        // 因此，不需要将 requestWrapper 和 responseWrapper 显式地传给下一个组件，Spring MVC 会处理
        // 但是，在 afterCompletion 中，我们需要确保能访问到 ContentCachingResponseWrapper
        // Spring 通常会传递你在 preHandle 中修改或包装过的 request/response 对象给 afterCompletion
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        // 通常在这里不做响应日志，因为响应体可能还没完全写入，特别是对于 @ResponseBody
        // 但如果你使用 ModelAndView，可以在这里记录 model 数据
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        try {
            // 确保我们操作的是 ContentCachingResponseWrapper
            // Spring MVC 应该会将 preHandle 中包装的 response 传递到这里
            if (response instanceof ContentCachingResponseWrapper) {
                ContentCachingResponseWrapper responseWrapper = (ContentCachingResponseWrapper) response;
                logResponse(responseWrapper, request.getRequestURI(), ex);
                // !!! 非常重要: 将缓存的响应体复制到实际的 ServletResponse 输出流中
                // 否则客户端将收不到任何响应体内容
                responseWrapper.copyBodyToResponse();
            } else {
                // 如果response不是ContentCachingResponseWrapper，可能意味着在preHandle中没有正确包装，
                // 或者中间某个环节替换了response对象。
                // 这种情况下，我们无法安全地读取响应体。
                logger.warn("Response object in afterCompletion is not a ContentCachingResponseWrapper for URI: {}. Cannot log response body.", request.getRequestURI());
            }
        } finally {
            UserContextHolder.clear(); // 清理 ThreadLocal
        }
    }

    private void logRequest(ContentCachingRequestWrapper request, String uri, String token) {
        StringBuilder reqLog = new StringBuilder();
        reqLog.append("\n------------------- Request Start -------------------\n");
        reqLog.append("URI         : ").append(uri).append("\n");
        reqLog.append("Method      : ").append(request.getMethod()).append("\n");
        reqLog.append("Token       : ").append(token).append("\n");
        reqLog.append("Remote Addr : ").append(request.getRemoteAddr()).append("\n");

        // 记录 Query 参数
        Map<String, String[]> paramMap = request.getParameterMap();
        if (!paramMap.isEmpty()) {
            reqLog.append("Parameters  : ");
            paramMap.forEach((key, valueArray) -> {
                // 使用 Apache Commons Lang 3 的 StringUtils.join
                reqLog.append(key).append("=").append(StringUtils.join(valueArray, ',')).append("; ");
            });
            // 移除末尾的 ", "
            if (reqLog.toString().endsWith(", ")) {
                reqLog.setLength(reqLog.length() - 2);
            }
            reqLog.append("\n");
        }

        // 记录请求体 (通常是 JSON)
        // ContentCachingRequestWrapper 已经缓存了请求体
        String requestBody = getRequestBody(request);
        if (!StringUtils.isEmpty(requestBody)) {
            reqLog.append("Request Body: ").append(requestBody).append("\n");
        }
        reqLog.append("------------------- Request End ---------------------\n");
        logger.info(reqLog.toString());
    }

    private String getRequestBody(ContentCachingRequestWrapper request) {
        byte[] buf = request.getContentAsByteArray();
        if (buf.length > 0) {
            try {
                // 尝试使用请求中指定的编码，如果未指定，则用 UTF-8
                String characterEncoding = request.getCharacterEncoding();
                return new String(buf, 0, buf.length, characterEncoding != null ? characterEncoding : StandardCharsets.UTF_8.name());
            } catch (UnsupportedEncodingException e) {
                logger.error("Failed to parse request body to string", e);
                return "[UNSUPPORTED ENCODING]";
            }
        }
        return "";
    }

    private void logResponse(ContentCachingResponseWrapper response, String uri, Exception ex) {
        StringBuilder respLog = new StringBuilder();
        respLog.append("\n------------------- Response Start -------------------\n");
        respLog.append("URI         : ").append(uri).append("\n");
        respLog.append("Status Code : ").append(response.getStatus()).append("\n");

        byte[] content = response.getContentAsByteArray();
        if (content.length > 0) {
            try {
                // 尝试使用响应中指定的编码，如果未指定，则用 UTF-8
                String characterEncoding = response.getCharacterEncoding();
                respLog.append("Response Body: ").append(new String(content, characterEncoding != null ? characterEncoding : StandardCharsets.UTF_8.name())).append("\n");
            } catch (UnsupportedEncodingException e) {
                logger.error("Failed to parse response body to string", e);
                respLog.append("Response Body: [UNSUPPORTED ENCODING]\n");
            }
        }

        if (ex != null) {
            respLog.append("Exception   : ").append(ex.getClass().getName()).append(": ").append(ex.getMessage()).append("\n");
            // 可以选择记录完整的堆栈信息
            // logger.error("Exception during request processing for URI: " + uri, ex);
        }
        respLog.append("------------------- Response End ---------------------\n");
        logger.info(respLog.toString());
    }
}