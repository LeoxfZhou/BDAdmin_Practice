package com.BackEndAdmin.util;

import lombok.Data;

/**
 * CaptchaVO (Captcha View Object) 类。
 *
 * 功能:
 * 这是一个视图对象，专门用于封装验证码接口返回给前端的数据。
 * 使用 VO (View Object) 是一种良好的实践，它可以让后端接口的返回结构清晰明了，
 * 并且可以避免直接暴露后端内部的实体类（Entity）或数据传输对象（DTO）的全部细节。
 *
 * 技术栈:
 * - Lombok:
 *   - @Data: 自动为此类的所有字段生成 getter、setter 方法，以及 toString, equals, hashCode 方法。
 *     这大大减少了样板代码。
 */
@Data
public class CaptchaVO {

    /**
     * 验证码的唯一标识符 (ID)。
     * 后端生成验证码后，会创建一个唯一的 ID 与之对应。
     * 这个 ID 会连同验证码图片一起返回给前端。
     * 当用户提交表单（如登录）时，需要将这个 ID 和用户输入的验证码文本一起传回后端，
     * 以便后端能根据 ID 找到正确的验证码答案进行比对。
     */
    private String captchaId;

    /**
     * 验证码图片的 Base64 编码字符串。
     * 图片被转换成 Base64 格式后，可以作为文本字符串直接嵌入到 JSON 响应中。
     * 前端接收到这个字符串后，可以将其设置为 <img> 标签的 src 属性（使用 Data URL 格式），
     * 从而直接在页面上显示图片，而无需再次向服务器请求图片资源。
     * 格式通常是 "data:image/png;base64,..."
     */
    private String captchaImage;
}
