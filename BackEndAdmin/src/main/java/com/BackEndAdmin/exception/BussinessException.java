package com.BackEndAdmin.exception;

import com.BackEndAdmin.response.ResponseCode;
import lombok.Getter;

/**
 * 自定义业务异常类 (BusinessException)。
 *
 * 功能:
 * 用于在业务逻辑处理过程中，当遇到可预见的、非正常的业务场景时（例如“用户名已存在”、“余额不足”），
 * 主动抛出此异常。与系统级的 `NullPointerException` 等运行时异常不同，业务异常是程序逻辑的一部分。
 *
 * 为什么要自定义异常？
 * 1. 区分异常类型：可以将业务逻辑错误与系统级错误、网络错误等区分开。
 * 2. 携带额外信息：可以在异常对象中携带更多上下文信息，比如自定义的错误码 `code`。
 * 3. 统一处理：可以创建一个全局异常处理器（如 `ControllerExceptionHandler`），专门捕获这类异常，
 *    并将其转换为统一格式的、对前端友好的 JSON 响应。
 *
 * 为什么继承 `RuntimeException`？
 * 继承 `RuntimeException`（非受检异常）而不是 `Exception`（受检异常）意味着我们不需要在每个
 * 可能抛出此异常的方法签名上都使用 `throws` 关键字声明。在现代 Spring 应用中，这是一种常见的做法，
 * 因为事务管理等机制通常只对 `RuntimeException` 进行回滚，并且可以减少代码的冗余。
 *
 */
@Getter // 使用 @Getter 代替 @Data，因为我们不需要 setter 等其他功能
public class BussinessException extends RuntimeException {

    /**
     * 自定义的业务状态码。
     * 这个 code 会被全局异常处理器捕获，并放入最终返回给前端的 JSON 响应中。
     */
    private Integer code;

    /**
     * 构造函数，允许传入一个包含 code 和 message 的 ResponseCode 枚举实例。
     * 这是最推荐的使用方式。
     *
     * @param responseCode 定义好的业务状态码枚举
     */
    public BussinessException(ResponseCode responseCode) {
        // 调用父类 RuntimeException 的构造函数，设置异常信息
        super(responseCode.getMsg());
        // 设置自定义的业务状态码
        this.code = responseCode.getCode();
    }

    /**
     * 构造函数，允许传入自定义的错误消息。
     * 此时，code 将为 null。
     *
     * @param message 错误消息
     */
    public BussinessException(String message) {
        super(message);
    }

    /**
     * 构造函数，允许传入自定义的 code 和 message。
     *
     * @param code    自定义业务状态码
     * @param message 错误消息
     */
    public BussinessException(Integer code, String message) {
        super(message);
        this.code = code;
    }
}
