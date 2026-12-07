package com.rahul.interceptorDemo.interceptors;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthorizationInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        String userRole = request.getHeader("x-user-role");
        if (userRole == null || !userRole.equals("ADMIN"))
        {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.setContentType("application/json");
            response.getWriter().write(
                    "{\n" +
                            "\t\"Message\" : \"you are not authorized for this transaction\"\n" +
                            "}"
            );
            return false;
        }

        return true;
    }
}
