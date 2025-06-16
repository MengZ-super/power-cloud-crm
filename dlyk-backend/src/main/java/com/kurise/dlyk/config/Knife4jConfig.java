package com.kurise.dlyk.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Knife4jConfig {

    @Bean
    public OpenAPI springShopOpenAPI() {
        return new OpenAPI()
        // 接口文档标题
        .info(new Info().title("动力云客CRM管理系统Knife4J文档")
              // 接口文档简介
              .description("动力云客api接口文档")
              // 接口文档版本
              .version("1.0-SNAPSHOT")
              // 开发者联系方式
              .contact(new Contact().name("Kurise")
                       .email("3067168909@qq.com")))
        .externalDocs(new ExternalDocumentation()
                      .description("动力云客api接口文档")
                      .url("http://localhost:8090"));
    }
}
