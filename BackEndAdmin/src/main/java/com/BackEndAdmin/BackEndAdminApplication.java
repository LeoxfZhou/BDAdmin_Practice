package com.BackEndAdmin;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot 主启动类。
 *
 * 技术栈:
 * - @SpringBootApplication: 这是 Spring Boot 的核心注解，它是一个组合注解，
 *   包含了 @Configuration, @EnableAutoConfiguration, 和 @ComponentScan。
 *   - @Configuration: 声明当前类是一个配置类，用于定义 Bean。
 *   - @EnableAutoConfiguration: 启用 Spring Boot 的自动配置机制，根据项目依赖自动配置 Spring 和第三方库。
 *   - @ComponentScan: 自动扫描并加载符合条件的组件（如 @Component, @Service, @Repository, @Controller 等）。
 *
 * - @MapperScan: 这是 MyBatis-Spring 整合库提供的注解。
 *   - 功能: 指定要扫描的 Mapper 接口的包路径。MyBatis 会为这些接口创建代理实现，
 *     这样我们就可以在 Service 层直接注入并使用它们，而无需编写具体的实现类。
 */
@SpringBootApplication
@MapperScan("com.BackEndAdmin.mapper")
public class BackEndAdminApplication {

	/**
	 * Java 应用程序的主入口方法。
	 * @param args 命令行参数
	 */
	public static void main(String[] args) {
		// SpringApplication.run(...) 方法会启动整个 Spring Boot 应用。
		// 它会创建一个 Spring 应用上下文（ApplicationContext），并加载所有定义的 Bean。
		SpringApplication.run(BackEndAdminApplication.class, args);
		System.out.println("Hello"); // 这行代码通常用于启动后在控制台输出一个简单的提示，表示应用已成功启动。
	}

}
