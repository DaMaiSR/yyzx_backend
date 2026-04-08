package com.cqupt.config;

/**
 * @Author Esther
 * @Date $2025/6/21 $08:20
 * @Version 1.0
 * @注释
 */


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.Contact;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

@Configuration
@EnableSwagger2 // 启动swagger自动配置
public class Swagger2Config {
    // Swagger2帮助我们生成接口文档
    // 1. 配置生成的文档信息，如文档的名称、作者、版本
    // 2. 配置生成的规则

    // Docket：封装接口信息，以定义API文档的生成规则
    @Bean
    public Docket getDocket() {
        // 封装封面信息对象
        ApiInfoBuilder apiInfoBuilder = new ApiInfoBuilder();
        apiInfoBuilder.title("《养老中心》后端接口文档")
                .description("文档说明：《养老中心》后端接口文档")
                .version("v2.1.1")
                .contact(new Contact("zxz", null,"844214992@qq.com"));
        // ApiInfo apiInfo = apiInfoBuilder.build();

        // 设置文档基本信息，指定生成的文档的生成规则
        return new Docket(DocumentationType.SWAGGER_2)
                .apiInfo(apiInfoBuilder.build())
                .select()
                .apis(RequestHandlerSelectors.basePackage("com.cqupt.controller"))
                .paths(PathSelectors.any()) // 指定路径为com.cqupt.controller下的所有路径
                .build();
    }
}
