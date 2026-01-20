package com.BackEndAdmin.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 业务响应状态码枚举。
 *
 * 功能:
 * 这个枚举类集中定义了应用中所有可能出现的业务状态码和对应的默认消息。
 * 使用枚举来管理状态码有以下好处：
 * 1. 可读性高：`ResponseCode.USERNAME_EXIST` 比硬编码的数字 `1001` 更容易理解。
 * 2. 易于维护：所有状态码都集中在一个地方，方便添加、修改和查找。
 * 3. 类型安全：防止因输错数字而导致的 bug。
 * 4. 避免魔法值：消除了代码中散落的、含义不明的数字和字符串。
 *
 * 技术栈:
 * - Java Enum: Java 提供的枚举类型。
 * - Lombok:
 *   - @Getter: 为所有字段生成 public 的 getter 方法。
 *   - @AllArgsConstructor: 生成一个包含所有字段的构造方法。对于枚举来说，这通常是私有的。
 */
@Getter
@AllArgsConstructor
public enum ResponseCode {

    // --- 通用状态码 ---
    SUCCESS(200, "操作成功"),
    FAIL(400, "操作失败"), // 通常用于客户端参数错误等
    NOT_FOUND(404, "资源不存在"), // 对应 HTTP 404
    INTERNAL_ERROR(500, "服务器内部错误"), // 对应 HTTP 500

    // --- 业务相关状态码 (1000-1999) ---
    USERNAME_EXIST(1001, "用户名已存在");

    // --- 其他业务模块的状态码可以继续在这里添加 ---
    // 例如：ORDER_NOT_FOUND(2001, "订单不存在")


    /**
     * 状态码
     */
    private final Integer code;

    /**
     * 状态码对应的默认消息
     */
    private final String msg;
}
