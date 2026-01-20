package com.BackEndAdmin.mapper;

import com.BackEndAdmin.entity.Admin;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * AdminMapper 接口，用于操作数据库中的 `bdadmin_main` 表。
 *
 * 功能:
 * 这个接口定义了对 Admin 实体（即 `bdadmin_main` 表）的数据库操作方法。
 * 通过继承 MyBatis-Plus 的 BaseMapper，它自动拥有了一系列常用的 CRUD (创建、读取、更新、删除) 方法，
 * 例如 insert, deleteById, updateById, selectById, selectList 等，无需我们手动编写 SQL 语句。
 *
 * 技术栈:
 * - MyBatis-Plus:
 *   - BaseMapper: 这是 MyBatis-Plus 提供的一个泛型接口。我们只需要让自己的 Mapper 接口继承它，
 *     并指定泛型为对应的实体类（这里是 Admin），就可以获得大量预定义的数据库操作方法。
 *   - @MapperScan (在主启动类中): Spring Boot 启动时会扫描这个接口，并为它创建一个动态代理实现，
 *     然后注册到 Spring 容器中，这样我们就可以在 Service 层直接注入并使用 AdminMapper。
 *
 * 如果有复杂的、BaseMapper 没有提供的 SQL 操作（例如多表连接查询），
 * 我们可以在这个接口中定义新的方法，并使用 @Select, @Insert, @Update, @Delete 注解来编写对应的 SQL，
 * 或者使用 XML 文件来编写 SQL。
 */
public interface AdminMapper extends BaseMapper<Admin> {

    // 目前这个接口是空的，因为它继承了 BaseMapper<Admin>，已经拥有了所有基础的 CRUD 功能。
    // 如果需要自定义 SQL 查询，可以在这里添加方法。
    //
    // 示例:
    // /**
    //  * 根据用户名查找管理员
    //  * @param username 用户名
    //  * @return Admin 对象
    //  */
    // @Select("SELECT * FROM bdadmin_main WHERE username = #{username}")
    // Admin findByUsername(String username);

}
