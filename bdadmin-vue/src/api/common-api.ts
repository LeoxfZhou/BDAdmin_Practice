/**
 * 文件作用:
 * 封装所有通用的、不属于特定业务模块的 API 请求。
 * 例如：获取验证码、文件上传等。
 *
 * 技术栈:
 * - Axios: 通过我们封装的 `request` 工具函数来使用。
 */

// 导入封装好的 Axios 实例。
import request from '@/utils/request';

// 创建并导出一个包含所有通用 API 方法的对象。
export const commonApi = {
    /**
     * 获取图形验证码。
     * @returns Axios Promise
     */
    getCaptcha: () => {
        return request({
            url: '/common/getCaptcha', // 接口地址
            method: 'get'            // 请求方法
        });
    }
    // 未来可以添加更多通用接口，例如：
    // uploadFile: (file) => { ... }
};
