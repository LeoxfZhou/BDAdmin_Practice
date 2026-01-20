package com.BackEndAdmin.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * Admin 实体类，代表管理员用户。
 * 这个类映射到数据库中的 `bdadmin_main` 表。
 *
 * 技术栈:
 * - Lombok: 一个 Java 库，可以通过注解自动生成样板代码，如 getter, setter, toString, equals, hashCode 等。
 *   - @Data: Lombok 的一个便捷注解，它包含了 @Getter, @Setter, @ToString, @EqualsAndHashCode 和 @RequiredArgsConstructor 的功能。
 * - MyBatis-Plus: 一个 MyBatis 的增强工具，在 MyBatis 的基础上只做增强不做改变，为简化开发、提高效率而生。
 *   - @TableName: 指定这个实体类对应的数据库表名。
 *   - @TableId: 指定表的主键字段。
 *   - @TableField: 指定非主键字段。
 * - Swagger (OpenAPI 3):
 *   - @Schema: 用于描述一个模型（实体）或其属性。在生成的 API 文档中提供额外信息。
 */
@Data // Lombok 注解，自动生成 getter, setter, toString 等方法
@TableName("bdadmin_main") // MyBatis-Plus 注解，指定数据库表名为 "bdadmin_main"
@Schema(description = "管理员实体") // Swagger 注解，在 API 文档中为此模型添加描述
public class Admin {

    /**
     * 主键 ID。
     * @TableId(type = IdType.AUTO) 表示这是主键，并且主键策略是自增长。
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 用户名。
     */
    @Schema(description = "用户名")
    private String username;

    /**
     * 用户密码。
     */
    private String userpwd;

    /**
     * 姓名。
     */
    private String name;

    /**
     * 性别。
     */
    private String sex;

    /**
     * 电话。
     */
    private String tel;

    /**
     * 用户头像的 URL 或路径。
     */
    private String avatar;

    /**
     * 验证码 ID。
     * @TableField(exist = false) 表示这个字段在数据库表中不存在，它只是一个临时数据传输字段。
     * 通常用于在登录请求中传递验证码的唯一标识。
     */
    @TableField(exist = false)
    @Schema(description = "验证码ID")
    private String captchaId;

    /**
     * 验证码内容。
     * @TableField(exist = false) 表示这个字段在数据库表中不存在。
     * 用于在登录请求中传递用户输入的验证码。
     */
    @TableField(exist = false)
    @Schema(description = "验证码内容")
    private String captchaCode;

    /**
     * 登录成功后生成的 Token。
     * @TableField(exist = false) 表示这个字段在数据库表中不存在。
     * 用于在登录成功后返回给前端，作为后续请求的身份认证凭证。
     */
    @TableField(exist = false)
    @Schema(description = "登录成功后返回的Token")
    private String token;

}
