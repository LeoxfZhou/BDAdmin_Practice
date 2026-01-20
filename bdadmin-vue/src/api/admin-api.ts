/**
 * 文件作用:
 * 封装所有与 "管理员(Admin)" 模块相关的 API 请求。
 * 将 API 请求集中管理，可以提高代码的可维护性，并使组件逻辑更清晰。
 *
 * 技术栈:
 * - Axios: 基于 Promise 的 HTTP 客户端，通过我们封装的 `request` 工具函数来使用。
 */

// 导入封装好的 Axios 实例。
import request from '@/utils/request';

// 创建并导出一个包含所有管理员相关 API 方法的对象。
export const adminApi = {
    /**
     * 分页查询管理员列表。
     * @param params - 查询条件对象 (如 { name: '张三', tel: '138...' })，会作为请求体(body)发送。
     * @param pageNum - 当前页码。
     * @param limit - 每页条数。
     * @returns Axios Promise
     */
    queryPageList: (params: any, pageNum: number, limit: number) => {
        return request({
            url: '/admin/list', // 接口地址
            method: 'post',     // 请求方法
            // `params` 选项会将数据作为 URL 查询参数 (query string)，例如: /admin/list?pageNum=1&limit=10
            params: { pageNum, limit },
            // `data` 选项会将数据作为请求体 (request body) 发送，通常用于 POST 或 PUT 请求。
            data: params
        });
    },

    /**
     * 管理员登录。
     * @param data - 包含用户名和密码的登录信息对象。
     * @returns Axios Promise
     */
    login: (data: any) => {
        return request({
            url: '/admin/login',
            method: 'post',
            data
        });
    },

    /**
     * 管理员退出登录。
     * @returns Axios Promise
     */
    logout: () => {
        return request({
            url: '/admin/logout',
            method: 'post'
        });
    },

    /**
     * 新增一个管理员。
     * @param data - 管理员的详细信息对象。
     * @returns Axios Promise
     */
    add: (data: any) => {
        return request({
            url: '/admin/add',
            method: 'post',
            data
        });
    },

    /**
     * 修改一个已存在的管理员信息。
     * @param data - 包含管理员 ID 和需要更新的信息的对象。
     * @returns Axios Promise
     */
    update: (data: any) => {
        return request({
            url: '/admin/update',
            method: 'post',
            data
        });
    },

    /**
     * 根据 ID 删除一个管理员。
     * @param id - 要删除的管理员的 ID。
     * @returns Axios Promise
     */
    delete: (id: number) => {
        return request({
            url: '/admin/delete',
            method: 'post',
            params: { id } // 通常删除操作的 ID 会放在 URL 参数中
        });
    }
};
