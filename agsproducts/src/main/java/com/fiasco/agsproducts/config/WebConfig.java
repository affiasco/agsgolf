package com.fiasco.agsproducts.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("https://localhost:3001", "https://agsproducts.vercel.app")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("Origin", "Content-Type", "Accept", "Authorization", "Referer")
                .allowCredentials(true);

        registry.addMapping("/login/**")
                .allowedOrigins("https://localhost:3001", "https://agsproducts.vercel.app")
                .allowedMethods("GET", "POST")
                .allowedHeaders("Origin", "Content-Type", "Accept", "Authorization", "Referer")
                .allowCredentials(true);

        registry.addMapping("/logout")
                .allowedOrigins("https://localhost:3001", "https://agsproducts.vercel.app")
                .allowedMethods("POST", "OPTIONS")
                .allowedHeaders("Origin", "Content-Type", "Accept", "Authorization", "Referer")
                .allowCredentials(true);

    }
}
