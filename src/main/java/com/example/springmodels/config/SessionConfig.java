package com.example.springmodels.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.web.session.HttpSessionEventPublisher;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class SessionConfig implements WebMvcConfigurer {

    private final SessionTimeoutInterceptor sessionTimeoutInterceptor;
    private final SessionInfoInterceptor sessionInfoInterceptor;

    @Autowired
    public SessionConfig(SessionTimeoutInterceptor sessionTimeoutInterceptor,
                        SessionInfoInterceptor sessionInfoInterceptor) {
        this.sessionTimeoutInterceptor = sessionTimeoutInterceptor;
        this.sessionInfoInterceptor = sessionInfoInterceptor;
    }

    @Bean
    public HttpSessionEventPublisher httpSessionEventPublisher() {
        return new HttpSessionEventPublisher();
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(sessionTimeoutInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns("/login", "/registration", "/css/**", "/js/**", "/images/**", "/error");
        
        registry.addInterceptor(sessionInfoInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns("/login", "/registration", "/css/**", "/js/**", "/images/**", "/error");
    }
}

