package com.coherent.kyntra_auth_service.config;

import com.coherent.kyntra_auth_service.shared.lib.config.FeatureLimitInterceptor;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@RequiredArgsConstructor
public class WebConfig implements WebMvcConfigurer {

    private final FeatureLimitInterceptor featureLimitInterceptor;

    @Override
   public void addInterceptors(InterceptorRegistry registry) {
      registry.addInterceptor(featureLimitInterceptor).addPathPatterns("/api/**");
  }
}