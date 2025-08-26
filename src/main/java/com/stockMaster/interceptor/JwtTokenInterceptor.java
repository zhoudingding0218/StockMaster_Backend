package com.stockMaster.interceptor;


import com.stockMaster.common.BaseContext;
import com.stockMaster.properties.JwtProperties;
import com.stockMaster.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Interceptor for JWT token verification
 */
@Component
@Slf4j
public class JwtTokenInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtProperties jwtProperties;

    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        // Skip non-controller requests
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }
        String authHeader = request.getHeader(jwtProperties.getAdminTokenName());
        try {
            // Verify whether the frontend request carries a token
            String token = authHeader.substring(7);
            Claims claims = JwtUtil.parseJWT(jwtProperties.getAdminSecretKey(), token);
            Long userId = Long.valueOf(claims.get("userId").toString());
            BaseContext.setCurrentId(userId);
            // pass
            return true;
        } catch (Exception ex) {
            // Not passed, respond with 401 status code
            response.setStatus(401);
            return false;
        }
    }
}
