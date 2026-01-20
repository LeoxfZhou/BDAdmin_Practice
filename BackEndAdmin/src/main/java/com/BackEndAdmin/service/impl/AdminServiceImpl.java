package com.BackEndAdmin.service.impl;

import com.BackEndAdmin.entity.Admin;
import com.BackEndAdmin.mapper.AdminMapper;
import com.BackEndAdmin.service.AdminService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * AdminService 的实现类。
 *
 * 功能:
 * 这个类提供了 AdminService 接口中定义的业务逻辑的具体实现。
 * 它通过继承 MyBatis-Plus 的 ServiceImpl 类，自动获得了 IService 接口中所有方法的实现。
 *
 * 技术栈:
 * - Spring Framework:
 *   - @Service: 这是一个 Spring 的组件注解，它向 Spring 容器表明这个类是一个服务（Service）类。
 *     Spring 在组件扫描时会发现这个类，并创建它的一个实例（Bean），这样我们就可以在其他地方
 *     （比如 Controller）通过 @Autowired 注入这个 Service。
 * - MyBatis-Plus:
 *   - ServiceImpl<M, T>: 这是 IService 接口的默认实现类。
 *     - M: 泛型参数，代表 Mapper 接口的类型（这里是 AdminMapper）。
 *     - T: 泛型参数，代表实体类的类型（这里是 Admin）。
 *     通过继承这个类，我们无需手动实现 IService 中的每一个方法，ServiceImpl 已经帮我们做好了。
 *     它内部会持有 AdminMapper 的一个实例，并调用 Mapper 的方法来完成数据库操作。
 */
@Service // 声明这是一个 Service 层的 Bean
public class AdminServiceImpl extends ServiceImpl<AdminMapper, Admin> implements AdminService {

    // 这个类目前是空的，因为它继承了 ServiceImpl，已经拥有了所有基础业务方法的实现。
    // 当我们在 AdminService 接口中定义了自定义方法后，就需要在这个类中提供具体的实现。
    //
    // 示例 (假设在 AdminService 中定义了 login 方法):
    //
    // @Autowired
    // private AdminMapper adminMapper; // ServiceImpl 已经自动注入了 baseMapper，但也可以手动注入以明确依赖
    //
    // @Override
    // public Admin login(String username, String password) {
    //     // 1. 根据用户名查询用户
    //     QueryWrapper<Admin> queryWrapper = new QueryWrapper<>();
    //     queryWrapper.eq("username", username);
    //     Admin admin = adminMapper.selectOne(queryWrapper);
    //
    //     // 2. 检查用户是否存在
    //     if (admin == null) {
    //         throw new RuntimeException("用户不存在");
    //     }
    //
    //     // 3. 验证密码 (注意：实际项目中密码应该是加密存储的)
    //     if (!password.equals(admin.getUserpwd())) {
    //         throw new RuntimeException("密码错误");
    //     }
    //
    //     // 4. 登录成功，返回用户信息
    //     return admin;
    // }
}
