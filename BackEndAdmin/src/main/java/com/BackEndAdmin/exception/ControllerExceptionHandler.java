package com.BackEndAdmin.exception;

import com.BackEndAdmin.response.R;
import com.BackEndAdmin.response.ResponseCode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理器。
 *
 * 功能:
 * 这个类使用 AOP (面向切面编程) 的思想，集中捕获并处理在 Controller 层抛出的所有异常。
 * 这样做的好处是：
 * 1. 统一响应格式：无论发生何种异常，都能确保返回给前端的是统一的 JSON 格式（由 `R` 类定义）。
 * 2. 简化 Controller 代码：Controller 中的方法不再需要写大量的 try-catch 块，只需专注于业务逻辑，
 *    当发生错误时直接抛出异常即可。
 * 3. 分类处理异常：可以针对不同类型的异常，返回不同的 HTTP 状态码和错误信息。
 *
 * 技术栈:
 * - Spring MVC:
 *   - @RestControllerAdvice: 这是一个组合注解，相当于 @ControllerAdvice 和 @ResponseBody。
 *     - @ControllerAdvice: 声明这个类是一个控制器增强器，可以用于实现 @ExceptionHandler, @InitBinder, @ModelAttribute 等功能，
 *       作用范围是所有被 @RequestMapping 注解的控制器。
 *     - @ResponseBody: 表示这个类中所有被 @ExceptionHandler 注解的方法，其返回值都将直接作为 HTTP 响应的正文。
 *   - @ExceptionHandler: 声明一个方法是用来处理特定类型异常的。当匹配的异常在 Controller 中被抛出时，
 *     Spring 会调用这个方法来处理它。
 */
@RestControllerAdvice
public class ControllerExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(ControllerExceptionHandler.class);

    /**
     * 处理自定义的业务异常 (BussinessException)。
     * 这个处理器具有较高的优先级，因为 BussinessException 是 Exception 的子类。
     * Spring 会优先选择最匹配的处理器。
     *
     * @param e 捕获到的业务异常对象
     * @return 封装了业务错误码和错误信息的统一响应体
     */
    @ExceptionHandler(BussinessException.class)
    public R<Object> handleBussinessException(BussinessException e) {
        log.warn("业务异常: code={}, message={}", e.getCode(), e.getMessage());
        if (e.getCode() != null) {
            return R.fail(e.getCode(), e.getMessage());
        } else {
            return R.fail(e.getMessage());
        }
    }

    /**
     * 处理所有未被其他 @ExceptionHandler 方法捕获的通用异常 (Exception)。
     * 这个处理器是“兜底”的，用于处理所有意料之外的运行时异常，如 NullPointerException 等。
     *
     * @param e 捕获到的异常对象
     * @return 封装了通用服务器内部错误信息的统一响应体
     */
    @ExceptionHandler(Exception.class)
    public R<Object> handleException(Exception e) {
        // 对于未知的系统异常，记录 error 级别的日志，并包含完整的堆栈信息，方便排查问题。
        log.error("未捕获的系统异常", e);
        // 为了安全，不应将原始的、可能包含敏感信息的异常消息 e.getMessage() 直接暴露给前端。
        // 返回一个通用的、模糊的错误提示。
        return R.fail(ResponseCode.INTERNAL_ERROR);
    }
}
