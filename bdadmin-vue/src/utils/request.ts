/**
 * 文件作用:
 * 对 Axios HTTP 客户端进行二次封装。
 * 这是一个在前端项目中非常常见的实践，用于统一处理请求和响应。
 *
 * 功能:
 * 1. 创建一个 Axios 实例，并设置全局配置，如基础 URL (`baseURL`) 和超时时间 (`timeout`)。
 * 2. 设置请求拦截器 (Request Interceptor)，在每个请求发送前执行通用操作（例如，携带 Token）。
 * 3. 设置响应拦截器 (Response Interceptor)，在接收到响应后执行通用操作（例如，统一处理错误、剥离数据层）。
 *
 * 技术栈:
 * - Axios: 一个强大的、基于 Promise 的 HTTP 客户端。
 * - Element Plus (`ElMessage`): 用于显示全局错误提示。
 * - Vite 环境变量 (`import.meta.env`): 用于从 `.env` 文件中读取配置。
 */

import axios from 'axios';
import { ElMessage } from 'element-plus';

// 1. 创建 Axios 实例
const service = axios.create({
    /**
     * `baseURL` 会被添加到每个请求的 URL 前面。
     * `import.meta.env.VITE_APP_API_URL` 从环境变量文件 (`.env.development` 或 `.env.production`)
     * 中读取后端 API 的基础地址。例如: 'http://localhost:8080/bdadmin'
     */
    baseURL: import.meta.env.VITE_APP_API_URL,
    // 设置请求超时时间，单位是毫秒。如果请求超过 5 秒还没有响应，就会被中断。
    timeout: 5000
});

// 2. 请求拦截器
service.interceptors.request.use(
    config => {
        // 在请求发送之前可以做一些事情，比如统一添加 Token。
        const token = localStorage.getItem('satoken');
        if (token && config.headers) {
            // 将 Token 添加到请求头中。
            // 后端可以从请求头中获取这个 Token 来验证用户身份。
            config.headers['satoken'] = token;
        }
        return config; // 必须返回 config 对象，否则请求会被阻塞。
    },
    error => {
        // 处理请求错误
        console.error('Request Error:', error); // for debug
        return Promise.reject(error);
    }
);

// 3. 响应拦截器
service.interceptors.response.use(
    /**
     * 如果 HTTP 状态码在 2xx 范围内，会触发这个函数。
     */
    response => {
        // `response.data` 是后端返回的 JSON 对象，例如 { code: 200, msg: '成功', data: { ... } }
        const res = response.data;

        // 根据后端返回的业务状态码 `code` 进行判断。
        if (res.code !== 200) {
            // 如果 code 不是 200，说明业务逻辑上出现了错误。
            // 使用 Element Plus 的 ElMessage 组件显示错误信息。
            ElMessage.error(res.msg || 'Error');

            // 返回一个被拒绝的 Promise，这样在 `.catch()` 中可以捕获到这个错误。
            return Promise.reject(new Error(res.msg || 'Error'));
        } else {
            // 如果 code 是 200，说明业务成功。
            // 直接返回后端 JSON 中的 `data` 部分，这样在 API 调用层就可以直接获取到核心数据。
            // 例如 `const userList = await api.getUserList()`，`userList` 就是 `res.data`。
            return res;
        }
    },
    /**
     * 如果 HTTP 状态码超出了 2xx 范围，会触发这个函数。
     * 例如 404, 500, 或者网络断开。
     */
    error => {
        console.error('Response Error:', error); // for debug
        // 显示通用的网络错误信息。
        ElMessage.error(error.message || '网络请求错误');
        return Promise.reject(error);
    }
);

// 导出配置好的 Axios 实例
export default service;
