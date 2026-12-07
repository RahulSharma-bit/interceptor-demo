package com.rahul.interceptorDemo.interceptors;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
public class LoggingInterceptor implements HandlerInterceptor {
    /*
    preHandle
    postHandle
    afterCompletion
     */

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) {
        /*
        HandlerMethod method = (HandlerMethod) handler;
        String controllerName = method.getBeanType().getName();
        String methodName = method.getMethod().getName();
        System.out.println("preHandler Called.. with method name " + methodName + " on controller " + controllerName );
         */

        System.out.println("<========================================== incoming Request ==========================================>");
        System.out.println( "Request URI : " + request.getMethod()  + request.getRequestURI());
        System.out.println("Request Parameters : " + request.getQueryString());
        System.out.println("Client IP : " + request.getRemoteAddr());
        System.out.println("Token Header : " + request.getHeader("token"));

        if (handler instanceof HandlerMethod method) {
            System.out.println("Controller : " + method.getBeanType().getName());
            System.out.println("Controller Method : " + method.getMethod().getName());
        }

        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request,
                           HttpServletResponse response,
                           Object handler,
                           ModelAndView modelAndView) throws Exception {
//        System.out.println("postHandle Called..");
    }

    @Override
    public void afterCompletion(HttpServletRequest request,
                                HttpServletResponse response,
                                Object handler,
                                Exception ex) throws Exception {
//        System.out.println("after completion called..");
    }


}
