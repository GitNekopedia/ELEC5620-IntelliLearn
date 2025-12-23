package com.intellilearn.intellilearn.interceptor;

import com.intellilearn.intellilearn.Utils.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Map;

@Component
public class JwtAuthenticationInterceptor implements HandlerInterceptor {
    private JwtUtil jwtUtil;
    public JwtAuthenticationInterceptor(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String requestURI = request.getRequestURI();
        System.out.println("Request URI: " + requestURI); // 打印请求路径
        String authorizationHeader = request.getHeader("Authorization");
        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        String token = authorizationHeader.substring(7);
        try {
            // 使用 parseToken 方法解析 JWT 令牌
            Map<String, Object> claims = jwtUtil.parseToken(token);
            // 从 claims 中提取用户 ID
            Integer stuId = (Integer) claims.get("id");

            // 在请求中存储用户 ID
            request.setAttribute("stuId", stuId);
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        return true;
    }
}
