package com.wray.hjzdm.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Spring Security 配置类
 * 开发环境下禁用默认认证，使用自定义的 JWT 拦截器
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable()  // 禁用 CSRF（使用 JWT）
            .authorizeRequests()
                .antMatchers("/user/login", "/user/register").permitAll()  // 允许登录注册
                .antMatchers("/goods/**").permitAll()  // 允许商品相关接口
                .antMatchers("/disclosure/**").permitAll()  // 允许投稿相关接口
                .antMatchers("/comment/**").permitAll()  // 允许评论相关接口
                .antMatchers("/notification/**").permitAll()  // 允许通知相关接口
                .antMatchers("/ws/**").permitAll()  // 允许 WebSocket
                .antMatchers("/static/**").permitAll()  // 允许静态资源
                .antMatchers("/error").permitAll()  // 允许错误页面
                .anyRequest().permitAll();  // 其他所有请求都允许（开发环境）
        
        return http.build();
    }
}
