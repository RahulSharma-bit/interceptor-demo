package com.rahul.interceptorDemo.interceptors;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class TimingInterCeptor implements HandlerInterceptor {
    long currentTimeMillis;
    long outTimeMillis;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        currentTimeMillis = System.currentTimeMillis();

        return true;
    }


    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,
                                 @Nullable Exception ex) throws Exception {
        outTimeMillis = System.currentTimeMillis();
        System.out.println("The request took : " + (outTimeMillis - currentTimeMillis) + " ms");
    }
}
