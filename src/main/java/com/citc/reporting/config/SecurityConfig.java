package com.citc.reporting.config;

import com.citc.reporting.handler.OAuth2AuthenticationSuccessHandler;
import com.citc.reporting.service.user.*;
import com.citc.reporting.util.JwtTokenUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
@RequiredArgsConstructor
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    private final CustomUserDetailsService userDetailsService;
    private final JwtAuthenticationEntryPoint unauthorizedHandler;
    private final CustomOAuth2UserService customOAuth2UserService;
    private final OAuth2AuthenticationSuccessHandler oAuth2AuthenticationSuccessHandler;
    private final OAuth2AuthenticationFailureHandler oAuth2AuthenticationFailureHandler;
    private final JwtTokenUtil jwtTokenUtil; // 添加 JwtTokenUtil 依赖

    @Bean
    public JwtAuthenticationFilter jwtAuthenticationFilter() {
        return new JwtAuthenticationFilter(jwtTokenUtil, userDetailsService);
    }

    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userDetailsService).passwordEncoder(passwordEncoder());
    }

    @Bean
    @Override
    public AuthenticationManager authenticationManagerBean() throws Exception {
        return super.authenticationManagerBean();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }








    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.cors().and().csrf().disable()
                .exceptionHandling().authenticationEntryPoint(unauthorizedHandler).and()
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS).and()
                .authorizeRequests()
                // 允许认证相关的端点公开访问
                .antMatchers("/api/auth/**").permitAll()
                .antMatchers("/api/public/**").permitAll()
                .antMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()
                .antMatchers("/uploads/**").permitAll()
                // 添加文件上传接口的权限配置
                .antMatchers(HttpMethod.POST, "/api/file/upload").authenticated() // 需要认证但跳过multipart处理
                // OAuth2 登录端点允许访问
                .antMatchers("/oauth2/**", "/login/oauth2/**").permitAll()
                // 其他API需要认证
                .antMatchers("/api/**").authenticated()
                .anyRequest().authenticated()
                .and()
                // 配置 OAuth2 登录
                .oauth2Login()
                .authorizationEndpoint()
                .baseUri("/api/auth/oauth2/authorization")  // 自定义授权端点
                .and()
                .redirectionEndpoint()
                .baseUri("/api/auth/oauth2/callback/*")     // 自定义回调端点
                .and()
                .userInfoEndpoint()
                .userService(customOAuth2UserService)       // 自定义用户服务
                .and()
                .successHandler(oAuth2AuthenticationSuccessHandler)  // OAuth2 成功处理器
                .failureHandler(oAuth2AuthenticationFailureHandler)  // OAuth2 失败处理器
                .and()
                // 禁用默认的表单登录和HTTP Basic
                .formLogin().disable()
                .httpBasic().disable()
                .logout().disable();

        // 添加JWT过滤器
        http.addFilterBefore(jwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);
    }






}