package com.BackEndAdmin.controller;

import com.BackEndAdmin.response.R;
import com.BackEndAdmin.util.CaptchaCache;
import com.BackEndAdmin.util.CaptchaVO;
import com.google.code.kaptcha.impl.DefaultKaptcha;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Base64;
import java.util.UUID;

/**
 * 通用功能控制器。
 *
 * 功能:
 * 提供一些不属于特定业务模块的通用功能，例如生成验证码、文件上传等。
 *
 * 技术栈:
 * - Spring MVC: 处理 HTTP 请求。
 * - Kaptcha: 用于生成图形验证码。
 * - Java IO / NIO: 用于文件操作。
 */
@RestController
@CrossOrigin
public class CommonController {

    @Resource // 注入 Kaptcha 验证码生成器 Bean
    private DefaultKaptcha defaultKaptcha;

    @Resource // 注入验证码缓存工具
    private CaptchaCache captchaCache;

    // 从 application.properties 或 application.yml 中注入文件上传目录的配置
    @Value("${file.upload-dir}")
    private String uploadDir;

    /**
     * 获取图形验证码接口。
     *
     * 流程:
     * 1. 使用 Kaptcha 生成验证码文本和对应的图片。
     * 2. 将图片转换为 Base64 编码的字符串，方便在 HTML 中直接显示。
     * 3. 生成一个唯一的 ID (UUID) 作为此验证码的标识。
     * 4. 将 UUID 和验证码文本（正确答案）存入缓存（如 Redis 或内存缓存）。
     * 5. 将 UUID 和 Base64 图片字符串返回给前端。
     *
     * @return 包含验证码 ID 和 Base64 图片的响应对象。
     */
    @GetMapping("/common/getCaptcha")
    public R<CaptchaVO> getCaptcha() throws IOException {
        // 1. 生成文字验证码 (例如 "4321")
        String text = defaultKaptcha.createText();
        // 2. 根据文字生成图片
        BufferedImage image = defaultKaptcha.createImage(text);

        // 3. 将图片转换为 Base64 编码的字符串
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        ImageIO.write(image, "jpg", os); // 将图片写入字节数组输出流
        String base64Code = Base64.getEncoder().encodeToString(os.toByteArray());

        // 4. 生成一个唯一的 ID，用于后续验证时查找对应的验证码文本
        String uuid = UUID.randomUUID().toString().replace("-", "");

        // 5. 将验证码文本存入缓存，并设置一个过期时间
        captchaCache.storeCaptcha(uuid, text);

        // 6. 准备返回给前端的数据
        CaptchaVO vo = new CaptchaVO();
        vo.setCaptchaId(uuid); // 验证码唯一 ID
        // 拼接成 Data URL 格式，前端可以直接用在 <img> 标签的 src 属性上
        vo.setCaptchaImage("data:image/png;base64," + base64Code);

        return R.success(vo);
    }

    /**
     * 文件上传接口。
     *
     * 流程:
     * 1. 接收前端通过 multipart/form-data 形式上传的文件。
     * 2. 检查配置的上传目录是否存在，如果不存在则创建。
     * 3. 为了防止文件名冲突，生成一个新的唯一文件名（通常使用 UUID）。
     * 4. 将上传的文件保存到服务器指定目录。
     * 5. 将生成的新文件名返回给前端，前端可以保存这个文件名，用于后续访问或显示。
     *
     * @param file Spring MVC 封装的上传文件对象。
     * @return 包含新文件名的响应对象。
     */
    @PostMapping("/common/upload")
    public R<String> upload(@RequestParam("file") MultipartFile file) throws IOException {
        // 1. 检查上传目录是否存在
        File directory = new File(uploadDir);
        if (!directory.exists()) {
            directory.mkdirs(); // 如果不存在，则创建目录
        }

        // 2. 生成新的唯一文件名
        String originalFilename = file.getOriginalFilename();
        // 提取文件后缀，例如 ".jpg"
        String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
        // 使用 UUID 生成主文件名，确保唯一性
        String newFileName = UUID.randomUUID().toString().replace("-", "") + suffix;

        // 3. 创建目标文件对象
        File dest = new File(uploadDir + newFileName);

        // 4. 将上传的文件内容传输到目标文件
        file.transferTo(dest);

        // 5. 返回新生成的文件名
        // 前端可以通过 "配置的访问前缀" + newFileName 来访问这个文件
        // 例如: http://localhost:8080/profile/xxxxxxxx.jpg
        return R.success("上传成功", newFileName);
    }
}
