package com.BackEndAdmin.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.BackEndAdmin.entity.Admin;
import com.BackEndAdmin.exception.BussinessException;
import com.BackEndAdmin.response.R;
import com.BackEndAdmin.response.ResponseCode;
import com.BackEndAdmin.service.AdminService;
import com.BackEndAdmin.util.CaptchaCache;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 管理员管理模块的 Controller (控制器)。
 *
 * 功能:
 * 负责处理与管理员相关的 HTTP 请求，包括增、删、改、查、登录、退出等。
 *
 * 技术栈:
 * - Spring MVC:
 *   - @RestController: 声明这是一个 RESTful 风格的控制器，所有方法的返回值都将直接写入 HTTP 响应体。
 *   - @RequestMapping, @PostMapping, @GetMapping 等: 定义 URL 路径与处理方法的映射。
 *   - @RequestBody: 将 HTTP 请求的 JSON 正文内容，自动转换为 Java 对象。
 *   - @RequestParam: 从 URL 查询参数或表单数据中获取值。
 *   - @CrossOrigin: 允许来自不同源的跨域请求，方便前后端分离开发。
 * - Swagger (OpenAPI 3):
 *   - @Tag: 为 Controller 类在 Swagger UI 中分组和命名。
 *   - @Operation: 为单个 API 接口提供详细描述。
 * - MyBatis-Plus:
 *   - LambdaQueryWrapper: 提供了一种类型安全的方式来构建复杂的 SQL 查询条件。
 * - PageHelper: 一个流行的 MyBatis 分页插件，可以非常方便地实现分页查询。
 * - Sa-Token: 一个轻量级的 Java 权限认证框架，用于处理用户登录、权限控制等。
 * - Jakarta EE:
 *   - @Resource: JSR-250 标准注解，用于依赖注入，功能与 Spring 的 @Autowired 类似。
 */
@Tag(name = "管理员管理") // Swagger UI 中的标签
@RestController // 声明为 REST 控制器
@CrossOrigin // 允许跨域请求
public class AdminController {

    @Resource // 注入 AdminService，用于处理业务逻辑
    private AdminService adminService;

    @Resource // 注入验证码缓存工具
    private CaptchaCache captchaCache;

    @Operation(summary = "添加管理员") // Swagger UI 中的接口描述
    @PostMapping("/admin/add") // 映射到 POST /admin/add 请求
    public R<Long> add(@RequestBody Admin admin) {
        // 1. 检查用户名是否已存在
        LambdaQueryWrapper<Admin> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        // 使用方法引用 Admin::getUsername，更安全，避免硬编码字符串 "username"
        lambdaQueryWrapper.eq(Admin::getUsername, admin.getUsername());
        long count = adminService.count(lambdaQueryWrapper);
        if (count > 0) {
            // 如果用户名已存在，抛出自定义业务异常
            throw new BussinessException(ResponseCode.USERNAME_EXIST);
        }

        // 2. 处理默认头像
        if (admin.getAvatar() == null || admin.getAvatar().isEmpty()) {
            admin.setAvatar("default.png"); // 设置一个默认头像文件名
        }

        // 3. 密码加密存储
        // 使用 Spring 提供的 DigestUtils 工具类进行 MD5 加密。
        // 注意：MD5 在现代应用中已不推荐用于密码存储，因为它容易被彩虹表攻击。
        // 更安全的做法是使用 BCrypt、SCrypt 或 Argon2 等加盐哈希算法。
        String md5Password = DigestUtils.md5DigestAsHex(admin.getUserpwd().getBytes());
        admin.setUserpwd(md5Password);

        // 4. 保存到数据库
        adminService.save(admin);
        // 返回成功响应，并携带新创建的管理员 ID
        return R.success("添加成功", admin.getId());
    }

    @Operation(summary = "查询所有管理员(分页)")
    @PostMapping("/admin/list")
    public R<PageInfo<Admin>> list(@RequestBody Admin admin,
                                   @RequestParam(defaultValue = "1") Integer pageNum,
                                   @RequestParam(defaultValue = "10") Integer limit) {
        // 1. 设置分页参数
        // PageHelper.startPage 是一个线程绑定的操作，它会拦截接下来执行的第一次 MyBatis 查询，并自动为其添加分页逻辑。
        PageHelper.startPage(pageNum, limit);

        // 2. 构建查询条件
        LambdaQueryWrapper<Admin> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        // 动态 SQL: 如果传入的 admin 对象中 name 不为 null，则添加 name 的模糊查询条件
        lambdaQueryWrapper.like(admin.getName() != null, Admin::getName, admin.getName());
        // 动态 SQL: 如果传入的 tel 不为 null，则添加 tel 的模糊查询条件
        lambdaQueryWrapper.like(admin.getTel() != null, Admin::getTel, admin.getTel());

        // 3. 执行查询
        List<Admin> list = adminService.list(lambdaQueryWrapper);

        // 4. 封装分页结果
        // PageInfo 对象会包装查询结果列表，并包含总记录数、总页数、当前页码等分页信息。
        PageInfo<Admin> pageInfo = new PageInfo<>(list);
        return R.success(pageInfo);
    }

    @Operation(summary = "更新管理员")
    @PostMapping("/admin/update")
    public R<String> update(@RequestBody Admin admin) {
        if (admin.getId() == null) {
            return R.fail("ID不能为空");
        }
        // 调用 Service 层的更新方法
        boolean updated = adminService.updateById(admin);
        if (updated) {
            return R.success("更新成功");
        } else {
            return R.fail("更新失败，数据可能不存在");
        }
    }

    @Operation(summary = "删除管理员")
    @PostMapping("/admin/delete")
    public R<String> delete(@RequestParam Long id) {
        boolean removed = adminService.removeById(id);
        if (removed) {
            return R.success("删除成功");
        } else {
            return R.fail("删除失败，数据可能不存在");
        }
    }


    @Operation(summary = "管理员登录")
    @PostMapping("/admin/login")
    public R<Admin> login(@RequestBody Admin admin) {
        // 1. 校验验证码
        if (admin.getCaptchaId() == null || admin.getCaptchaCode() == null) {
            return R.fail("请输入验证码");
        }
        // 从缓存中验证用户输入的验证码是否正确
        boolean isVerify = captchaCache.validateCaptcha(admin.getCaptchaId(), admin.getCaptchaCode());
        if (!isVerify) {
            return R.fail("验证码错误");
        }

        // 2. 校验用户名和密码
        LambdaQueryWrapper<Admin> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Admin::getUsername, admin.getUsername());

        // 将用户输入的密码进行同样的 MD5 加密，然后与数据库中存储的加密密码进行比对
        String md5Password = DigestUtils.md5DigestAsHex(admin.getUserpwd().getBytes());
        wrapper.eq(Admin::getUserpwd, md5Password);

        Admin loginUser = adminService.getOne(wrapper);

        if (loginUser == null) {
            return R.fail("用户名或密码错误");
        }

        // 3. 登录成功，使用 Sa-Token 框架记录登录状态
        // StpUtil.login() 会为当前会话标记用户已登录，并生成一个 Token。
        StpUtil.login(loginUser.getId());

        // 4. 将生成的 Token 设置到返回给前端的用户对象中
        loginUser.setToken(StpUtil.getTokenValue());
        // 密码等敏感信息不应该返回给前端，这里为了简单起见返回了整个对象
        // 在实际项目中，应该创建一个 DTO (Data Transfer Object) 来返回部分信息。
        loginUser.setUserpwd(null); // 清空密码
        return R.success("登录成功", loginUser);
    }

    @Operation(summary = "退出登录")
    @PostMapping("/admin/logout")
    public R<String> logout() {
        // Sa-Token 提供的登出功能，会使当前会话的 Token 失效。
        StpUtil.logout();
        return R.success("退出成功");
    }

    @Operation(summary = "重置密码")
    @PostMapping("/admin/resetPwd")
    public R<String> resetPwd(@RequestParam Long id) {
        Admin admin = adminService.getById(id);
        if (admin == null) {
            return R.fail("管理员不存在");
        }
        // 将密码重置为 "123456" 的 MD5 值
        String md5Password = DigestUtils.md5DigestAsHex("123456".getBytes());
        admin.setUserpwd(md5Password);

        adminService.updateById(admin);
        return R.success("密码已重置为 123456");
    }
}
