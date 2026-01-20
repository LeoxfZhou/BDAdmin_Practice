package com.BackEndAdmin.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 静态资源映射配置类。
 *
 * 功能:
 * 这个配置类的主要作用是将特定的 URL 请求路径映射到服务器本地文件系统的某个目录。
 * 这在处理用户上传的文件（如图片、文档等）时非常有用，因为它允许浏览器直接通过 URL 访问这些文件。
 *
 * 技术栈:
 * - Spring MVC: Spring 框架中用于构建 Web 应用程序的模块。
 * - WebMvcConfigurer: Spring MVC 提供的一个接口，允许开发者自定义 Spring MVC 的配置。
 *   通过实现这个接口，我们可以添加自定义的拦截器、格式化器、资源处理器等。
 * - @Configuration: Spring 注解，表明这个类是一个配置类，Spring 容器会加载并处理其中的配置。
 * - @Value: Spring 注解，用于从配置文件 (application.properties 或 application.yml) 中读取配置项的值，并注入到类的字段中。
 */
@Configuration
public class FileConfig implements WebMvcConfigurer {

    // 从配置文件中读取文件上传后存储的目录路径。
    // 例如，在 application.properties 中可能有这样一行: file.upload-dir=/path/to/your/uploads/
    @Value("${file.upload-dir}")
    private String uploadDir;

    // 从配置文件中读取文件访问的 URL 前缀。
    // 例如，在 application.properties 中可能有这样一行: file.access-path=/profile/
    @Value("${file.access-path}")
    private String accessPath;

    /**
     * 配置静态资源处理器。
     * 这个方法允许我们添加自定义的规则，告诉 Spring MVC 如何处理静态资源的请求。
     *
     * @param registry 资源处理器注册表，我们可以在这里注册自己的资源处理器。
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 这里的配置意味着，当一个 HTTP 请求的 URL 路径匹配 accessPath + "**"
        // (例如，如果 accessPath 是 "/profile/"，那么像 "/profile/avatar.jpg" 这样的请求就会被匹配),
        // Spring MVC 会尝试从 "file:" + uploadDir 这个本地文件系统路径下查找对应的文件。
        //
        // 示例:
        // 假设 uploadDir = "/var/www/uploads/"
        // 假设 accessPath = "/media/"
        //
        // 当浏览器请求 http://yourdomain.com/media/image.png 时,
        // Spring Boot 会去服务器的 /var/www/uploads/image.png 文件来响应这个请求。
        //
        // "file:" 前缀是必须的，它告诉 Spring 这是一个文件系统路径，而不是一个 classpath 路径。
        registry.addResourceHandler(accessPath + "**")
                .addResourceLocations("file:" + uploadDir);
    }
}
