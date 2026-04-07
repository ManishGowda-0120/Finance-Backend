package com.finance.finance_backend.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class RoleInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        String role = request.getHeader("X-Role");

        // only admin can create
        if (request.getMethod().equals("POST")) {
            if (!"ADMIN".equalsIgnoreCase(role)) {
                response.sendError(403, "Only admin allowed");
                return false;
            }
        }

        return true;
    }
}