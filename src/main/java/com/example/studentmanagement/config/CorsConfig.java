package com.example.studentmanagement.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 跨域配置类
 * 
 * 解决前后端分离开发时的跨域问题
 * 
 * @Configuration: Spring的配置类注解
 *   - 标识该类为配置类
 *   - Spring会自动扫描并加载配置
 * 
 * 跨域问题说明：
 * - 浏览器的同源策略限制了不同源的HTTP请求
 * - 同源：协议、域名、端口都相同
 * - 前端页面和后端API通常不在同一个源，需要配置跨域
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    /**
     * 配置跨域请求
     * 
     * @param registry 跨域配置注册器
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")  // 允许所有路径的跨域请求
                .allowedOriginPatterns("*")  // 允许所有来源（Spring Boot 2.4+使用allowedOriginPatterns）
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")  // 允许的HTTP方法
                .allowedHeaders("*")  // 允许所有请求头
                .allowCredentials(true)  // 允许携带凭证（如Cookie）
                .maxAge(3600);  // 预检请求的缓存时间（秒）
    }
}
