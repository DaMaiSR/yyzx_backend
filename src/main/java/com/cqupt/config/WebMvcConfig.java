package com.cqupt.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.http.converter.support.AllEncompassingFormHttpMessageConverter;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Override
    public void configureMessageConverters(List<HttpMessageConverter<?>> converters) {
        // 添加表单消息转换器，支持application/x-www-form-urlencoded
        converters.add(new AllEncompassingFormHttpMessageConverter());
        
        // 添加JSON消息转换器
        converters.add(new MappingJackson2HttpMessageConverter());
    }
} 