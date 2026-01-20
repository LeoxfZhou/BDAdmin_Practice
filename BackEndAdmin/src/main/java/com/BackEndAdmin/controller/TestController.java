package com.BackEndAdmin.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 一个用于测试的 Controller。
 *
 * 注意：这个 Controller 当前被注释掉了，所以它不会被 Spring 容器加载，其中的接口也无法访问。
 * 这通常是在开发初期用于简单测试，之后被更正式的 Controller 替代时采取的做法。
 *
 * 技术栈:
 * - Spring MVC:
 *   - @RestController: 这是一个组合注解，相当于 @Controller 和 @ResponseBody。
 *     - @Controller: 声明这个类是一个 Spring MVC 的控制器。
 *     - @ResponseBody: 应用于整个类，表示这个类中所有方法的返回值都将直接作为 HTTP 响应的正文内容，
 *       通常是 JSON 或 XML 格式，而不是视图名。
 *   - @RequestMapping: 将 HTTP 请求映射到控制器的方法上。可以指定 URL 路径、HTTP 方法等。
 *   - @RequestParam: 将 HTTP 请求中的参数绑定到方法的参数上。
 */
//@RestController // 如果取消注释，这个类将成为一个处理 RESTful 请求的控制器
//@RequestMapping("/admin") // 如果取消注释，这个类中所有接口的 URL 都会带上 "/admin" 前缀
public class TestController {

    /**
     * 一个简单的 "sayHello" 接口。
     * 如果启用，它将处理对 "/admin/sayHello" 的请求。
     *
     * @param name 从请求参数中获取的名字，例如 /admin/sayHello?name=World
     * @return 返回一个字符串 "Hello" + name
     */
    @RequestMapping("/sayHello")
    public String sayHello(@RequestParam String name){
        return "Hello" + name;
    }
}
