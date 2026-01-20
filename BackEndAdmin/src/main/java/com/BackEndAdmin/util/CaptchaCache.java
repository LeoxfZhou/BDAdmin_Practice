package com.BackEndAdmin.util;

import jakarta.annotation.Resource;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

/**
 * 验证码缓存工具类。
 *
 * 功能:
 * 这个类负责将生成的验证码文本存储到 Redis 中，并提供验证功能。
 * 将验证码存入缓存（特别是像 Redis 这样的外部缓存）有几个好处：
 * 1. 设置过期时间：可以自动清理过期的验证码，避免无效数据堆积。
 * 2. 分布式支持：如果应用部署在多个服务器上（集群），使用集中的 Redis 缓存可以确保任何一台服务器都能验证由其他服务器生成的验证码。
 * 3. 安全性：验证码一旦被使用就立即删除，防止了同一个验证码被重复尝试（重放攻击）。
 *
 * 技术栈:
 * - Spring Data Redis: Spring 提供的用于简化 Redis 数据操作的框架。
 *   - StringRedisTemplate: 专门用于操作 Redis 中字符串类型数据的模板类。它自动处理了序列化和连接管理。
 * - Spring Framework:
 *   - @Component: 一个通用的 Spring 注解，表明这个类是一个组件。Spring 会创建它的实例并纳入容器管理，
 *     这样就可以在其他地方（如 Controller）通过 @Resource 或 @Autowired 注入它。
 */
@Component
public class CaptchaCache {

    // 注入 Spring 提供的 Redis 操作模板类。
    @Resource
    private StringRedisTemplate stringRedisTemplate;

    /**
     * 将验证码存储到 Redis 中。
     * @param key   验证码的唯一标识符 (通常是 UUID)。
     * @param value 验证码的文本内容 (例如 "4821")。
     */
    public void storeCaptcha(String key, String value) {
        // 构造一个在 Redis 中实际存储的 key。添加 "captcha:" 前缀是一种良好的实践，
        // 它可以作为命名空间，方便在 Redis 管理工具中查找和管理这类数据，同时避免与其他业务的 key 冲突。
        String redisKey = "captcha:" + key;

        // 使用 opsForValue() 获取操作字符串类型值的操作器。
        // 调用 set 方法，将键值对存入 Redis，并设置 2 分钟的过期时间。
        // 2 分钟后，这个键值对会自动从 Redis 中删除。
        stringRedisTemplate.opsForValue().set(redisKey, value, 2, TimeUnit.MINUTES);
    }

    /**
     * 验证用户输入的验证码是否正确。
     * 这是一个 "一次性" 验证，验证成功后会立即删除缓存中的验证码。
     * @param key   验证码的唯一标识符 (前端传回)。
     * @param value 用户输入的验证码文本。
     * @return 如果验证码正确，返回 true；否则返回 false。
     */
    public boolean validateCaptcha(String key, String value) {
        String redisKey = "captcha:" + key;

        // 从 Redis 中根据 key 获取存储的验证码文本。
        String storedValue = stringRedisTemplate.opsForValue().get(redisKey);

        // 检查：
        // 1. storedValue != null: 确保 Redis 中存在这个 key (即验证码未过期)。
        // 2. storedValue.equalsIgnoreCase(value): 不区分大小写地比较存储的值和用户输入的值。
        if (storedValue != null && storedValue.equalsIgnoreCase(value)) {
            // 验证成功，立即从 Redis 中删除该键，防止此验证码被再次使用。
            stringRedisTemplate.delete(redisKey);
            return true;
        }

        // 如果 Redis 中没有这个 key，或者值不匹配，则验证失败。
        return false;
    }
}
