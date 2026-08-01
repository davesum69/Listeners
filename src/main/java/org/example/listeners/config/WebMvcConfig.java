package org.example.listeners.config;

import org.example.listeners.interceptors.ExecutionInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // Register the interceptor and target specific URL paths
        registry.addInterceptor(new ExecutionInterceptor())
                .addPathPatterns("/v1/**");
    }
}
