package com.BackEndAdmin.service;

import com.BackEndAdmin.entity.Admin;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * AdminService 接口，定义了管理员相关的业务逻辑。
 *
 * 功能:
 * 这个接口是业务逻辑层的入口，它定义了对 Admin 实体可以执行的业务操作。
 * 它继承了 MyBatis-Plus 的 IService 接口，从而自动获得了一系列基础的业务逻辑方法，
 * 这些方法通常是对 Mapper 层方法的封装，例如 save, removeById, updateById, getById, list 等。
 *
 * 技术栈:
 * - MyBatis-Plus:
 *   - IService: 这是 MyBatis-Plus 提供的一个服务层泛型接口。通过继承它，我们的 Service 接口
 *     可以获得一系列标准的业务方法，这有助于保持业务逻辑层代码的统一性和简洁性。
 *     它还提供了一些比 Mapper 更强大的功能，比如批量操作（saveBatch, updateBatchById 等）。
 *
 * 为什么要使用 Service 层？
 * Service 层是业务逻辑的核心，它位于 Controller (控制层) 和 Mapper (数据访问层) 之间。
 * 它的主要职责是：
 * 1. 封装业务规则：例如，一个“注册”操作可能需要检查用户名是否已存在、密码是否符合强度要求、
 *    创建用户记录、发送欢迎邮件等。这些步骤组合在一起，构成一个完整的业务逻辑，应该放在 Service 层。
 * 2. 事务管理：通常，一个业务方法会涉及多次数据库读写操作。Service 层是声明事务（如使用 @Transactional 注解）
 *    的理想位置，以确保这些操作的原子性。
 * 3. 解耦：将业务逻辑从 Controller 中分离出来，使得 Controller 只关注于处理 HTTP 请求和响应，
 *    而 Service 则专注于业务本身，这让代码更清晰、更易于维护和测试。
 */
public interface AdminService extends IService<Admin> {

    // 目前这个接口是空的，因为它继承了 IService<Admin>，已经拥有了所有基础的业务功能。
    // 如果有自定义的、更复杂的业务逻辑（例如登录、修改密码等），应该在这里定义方法签名。
    //
    // 示例:
    // /**
    //  * 用户登录
    //  * @param username 用户名
    //  * @param password 密码
    //  * @return 登录成功返回 Admin 对象，否则抛出异常或返回 null
    //  */
    // Admin login(String username, String password);

}
