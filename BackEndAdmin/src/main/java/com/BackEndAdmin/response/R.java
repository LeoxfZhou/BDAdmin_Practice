package com.BackEndAdmin.response;

import lombok.Getter;

/**
 * 通用响应体封装类 (R 代表 Response 或 Result)。
 *
 * 功能:
 * 这个类用于将所有 Controller 的返回数据包装成一个统一的格式。
 * 这样做的好处是，前端可以始终以相同的方式处理后端响应，简化了前端的逻辑。
 * 一个标准的响应体通常包含状态码、消息和数据三部分。
 *
 * @param <T> 响应体中 `data` 字段的类型，使用泛型使其具有通用性。
 *
 * 技术栈:
 * - Lombok:
 *   - @Getter: 自动为所有字段生成 public 的 getter 方法。
 */
@Getter
public class R<T> {

    /**
     * 业务状态码。
     * 通常，我们会定义一个枚举（如 ResponseCode）来管理这些状态码。
     * 例如，200 代表成功，500 代表通用失败，1001 代表用户名已存在等。
     */
    private final Integer code;

    /**
     * 响应消息。
     * 用于向前端传递操作结果的文本描述，例如 "操作成功"、"用户名或密码错误"。
     */
    private final String msg;

    /**
     * 响应数据。
     * 泛型字段，用于存放实际的业务数据，例如用户信息、列表数据等。
     */
    private final T data;

    // --- 构造方法 ---
    // 构造方法被设为私有，强制外部代码通过静态工厂方法来创建 R 对象，
    // 这样可以使代码更具可读性，例如 R.success() 比 new R(...) 更清晰。

    private R(Integer code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    // --- 静态工厂方法 ---

    // --- 成功相关的静态方法 ---

    /**
     * 返回一个表示成功的响应，不包含数据。
     */
    public static <T> R<T> success() {
        return new R<>(ResponseCode.SUCCESS.getCode(), ResponseCode.SUCCESS.getMsg(), null);
    }

    /**
     * 返回一个表示成功的响应，包含自定义消息，不包含数据。
     */
    public static <T> R<T> success(String msg) {
        return new R<>(ResponseCode.SUCCESS.getCode(), msg, null);
    }

    /**
     * 返回一个表示成功的响应，包含数据。
     */
    public static <T> R<T> success(T data) {
        return new R<>(ResponseCode.SUCCESS.getCode(), ResponseCode.SUCCESS.getMsg(), data);
    }

    /**
     * 返回一个表示成功的响应，包含自定义消息和数据。
     */
    public static <T> R<T> success(String msg, T data) {
        return new R<>(ResponseCode.SUCCESS.getCode(), msg, data);
    }

    // --- 失败相关的静态方法 ---

    /**
     * 返回一个表示通用失败的响应。
     */
    public static <T> R<T> fail() {
        return new R<>(ResponseCode.FAIL.getCode(), ResponseCode.FAIL.getMsg(), null);
    }

    /**
     * 返回一个表示失败的响应，包含自定义消息。
     */
    public static <T> R<T> fail(String msg) {
        return new R<>(ResponseCode.FAIL.getCode(), msg, null);
    }

    /**
     * 返回一个表示失败的响应，包含自定义状态码和消息。
     */
    public static <T> R<T> fail(Integer code, String msg) {
        return new R<>(code, msg, null);
    }

    /**
     * 根据 ResponseCode 枚举返回一个失败的响应。
     * @param responseCode 包含 code 和 msg 的枚举实例。
     */
    public static <T> R<T> fail(ResponseCode responseCode) {
        return new R<>(responseCode.getCode(), responseCode.getMsg(), null);
    }
}
