package com.BackEndAdmin.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Swagger (OpenAPI 3) 配置类。
 *
 * 功能:
 * 这个类用于配置 Swagger UI，它是一个能根据你的 Spring Boot 应用的 Controller 自动生成交互式 API 文档的工具。
 * 开发者可以通过这个 UI 界面查看和测试所有的 API 接口。
 *
 * 技术栈:
 * - Springdoc-openapi (Swagger 3): 这是目前 Spring Boot 社区推荐的用于生成 OpenAPI 3 规范文档的库。
 *   它与 Spring Boot 2.x 和 3.x 集成得很好。
 * - @Configuration: 声明这是一个 Spring 配置类。
 * - @Bean: 告诉 Spring，这个方法返回的对象应该被注册为一个 Bean。
 *   Springdoc-openapi 会找到这个 OpenAPI 类型的 Bean，并用它来定制生成的 API 文档。
 */
@Configuration
public class SwaggerConfig {

    /**
     * 自定义 OpenAPI 的元数据。
     * 这些信息将显示在 Swagger UI 的顶部。
     *
     * @return 一个配置好的 OpenAPI 对象。
     */
    @Bean
    public OpenAPI customOpenAPI() {
        // OpenAPI 对象是 OpenAPI 3 规范的主要编程模型。
        return new OpenAPI()
                // .info() 方法用于设置 API 的基本信息。
                .info(new Info()
                        // API 文档的标题
                        .title("bdadmin API")
                        // API 文档的描述
                        .description("bdadmin后台管理系统功能接口文档")
                        // API 的版本号
                        .version("1.0")
                        // API 联系人信息
                        .contact(new Contact()
                                .name("Leo") // 联系人名字
                                .url("https://github.com/LeoxfZhou"))); // 联系人网址
    }
}
