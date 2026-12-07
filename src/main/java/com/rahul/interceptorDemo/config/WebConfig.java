package com.rahul.interceptorDemo.config;

import com.rahul.interceptorDemo.interceptors.AuthenticationInterceptor;
import com.rahul.interceptorDemo.interceptors.AuthorizationInterceptor;
import com.rahul.interceptorDemo.interceptors.LoggingInterceptor;
import com.rahul.interceptorDemo.interceptors.TimingInterCeptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    public LoggingInterceptor loggingInterceptor;
    public AuthenticationInterceptor authenticationInterceptor;
    public TimingInterCeptor timingInterCeptor;
    public AuthorizationInterceptor authorizationInterceptor;

    WebConfig(LoggingInterceptor loggingInterceptor,
              AuthenticationInterceptor authenticationInterceptor,
              TimingInterCeptor timingInterCeptor,
              AuthorizationInterceptor authorizationInterceptor
    ) {
        this.loggingInterceptor = loggingInterceptor;
        this.authenticationInterceptor = authenticationInterceptor;
        this.timingInterCeptor = timingInterCeptor;
        this.authorizationInterceptor = authorizationInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(timingInterCeptor).order(1);
        registry.addInterceptor(authenticationInterceptor)
                .addPathPatterns("/interceptor/**")
                .excludePathPatterns("/api/auth/login", "/api/public/**")
                .order(2);
        registry.addInterceptor(authorizationInterceptor).order(3);
        registry.addInterceptor(loggingInterceptor).order(4);


//        /api/ => exact
//        /api/* => one thing after api/
//        /api/** => anything after api/
    }
}
