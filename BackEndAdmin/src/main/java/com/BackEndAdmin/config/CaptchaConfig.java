package com.BackEndAdmin.config;

import com.google.code.kaptcha.impl.DefaultKaptcha;
import com.google.code.kaptcha.util.Config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.Properties;

/**
 * Kaptcha 验证码生成器的配置类。
 *
 * 功能:
 * 这个类负责配置和创建一个 Kaptcha 验证码生成器的实例，并将其注册为 Spring 容器中的一个 Bean。
 * 这样，在应用的其他地方（比如 Controller）就可以通过依赖注入来使用这个配置好的验证码生成器了。
 *
 * 技术栈:
 * - Kaptcha: 一个非常流行的 Java 验证码生成库。它可以生成带有扭曲文本和背景干扰的图片验证码。
 * - Spring Framework:
 *   - @Configuration: 声明这是一个 Spring 配置类。
 *   - @Bean: 告诉 Spring，这个方法将返回一个对象，该对象应该被注册为 Spring 应用上下文中的一个 Bean。
 *     Bean 的名字默认是方法名（在这里是 "getDefaultKaptcha"）。
 */
@Configuration
public class CaptchaConfig {

    /**
     * 创建并配置一个 DefaultKaptcha 实例。
     * @return 配置好的 DefaultKaptcha Bean。
     */
    @Bean
    public DefaultKaptcha getDefaultKaptcha() {
        // Kaptcha 的主要实现类
        DefaultKaptcha defaultKaptcha = new DefaultKaptcha();

        // Kaptcha 的配置是通过一个 Properties 对象来完成的。
        Properties properties = new Properties();

        // --- Kaptcha 详细配置项 ---

        // 验证码图片是否带边框。'yes' 或 'no'。
        properties.setProperty("kaptcha.border", "no");

        // 验证码文本的字体颜色。可以是颜色名称或 RGB 值。
        properties.setProperty("kaptcha.textproducer.font.color", "black");

        // 验证码图片的宽度，单位像素。
        properties.setProperty("kaptcha.image.width", "160");

        // 验证码图片的高度，单位像素。
        properties.setProperty("kaptcha.image.height", "60");

        // 验证码文本的字体大小。
        properties.setProperty("kaptcha.textproducer.font.size", "38");

        // 验证码中字符的个数。
        properties.setProperty("kaptcha.textproducer.char.length", "4");

        // 使用的字体。可以设置多个，用逗号隔开。Kaptcha 会随机选择一个。
        properties.setProperty("kaptcha.textproducer.font.names", "Arial,Courier,cmr10,宋体,楷体,微软雅黑");

        // 将配置属性集包装在一个 Config 对象中
        Config config = new Config(properties);

        // 将配置应用到 Kaptcha 实例
        defaultKaptcha.setConfig(config);

        // 返回配置完成的 Kaptcha 实例，Spring 会将其管理起来。
        return defaultKaptcha;
    }
}
