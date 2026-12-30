
package com.atguigu.gulimall.gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.CorsWebFilter;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;

@Configuration
public class GulimallCorsConfiguration {

//    @Bean
//    public CorsWebFilter corsWebFilter() {
//        UrlBasedCorsConfigurationSource source =
//                new UrlBasedCorsConfigurationSource();
//
//        CorsConfiguration corsConfiguration = new CorsConfiguration();
//
//        // 允许前端地址访问
//        corsConfiguration.addAllowedOrigin("http://localhost:8001");
//
//        // 允许所有请求头
//        corsConfiguration.addAllowedHeader("*");
//
//        // 允许所有请求方式
//        corsConfiguration.addAllowedMethod("*");
//
//        // 允许携带 Cookie
//        corsConfiguration.setAllowCredentials(true);
//
//        // 注册跨域配置
//        source.registerCorsConfiguration("/**", corsConfiguration);
//
//        return new CorsWebFilter(source);
//    }
}
