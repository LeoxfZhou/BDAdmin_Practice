/**
 * 文件作用:
 * 使用 Pinia 定义一个名为 'admin' 的 store，用于管理和持久化登录用户的状态信息。
 *
 * 功能:
 * 1. 存储用户的 token 和基本信息（如用户名、头像等）。
 * 2. 提供 `setLoginInfo` action，在用户登录成功后，将信息保存到 store 和 localStorage。
 * 3. 提供 `clearLoginInfo` action，在用户退出登录时，清除 store 和 localStorage 中的信息。
 * 4. 初始化时，尝试从 localStorage 恢复登录状态，防止页面刷新后状态丢失。
 *
 * 技术栈:
 * - Pinia: Vue 的官方状态管理库。
 * - Vue 3 Composition API (`ref`, `reactive`): 用于创建响应式数据。
 */

// 从 'pinia' 导入 `defineStore` 函数，用于定义一个 store。
import { defineStore } from 'pinia';
// 从 'vue' 导入 `ref` 和 `reactive`，用于创建响应式状态。
import { ref, reactive } from 'vue';

/**
 * 定义并导出 `useAdminStore`。
 * `defineStore` 接受两个参数:
 * 1. store 的唯一 ID (这里是 'admin')。
 * 2. 一个 setup 函数 (箭头函数)，用于定义 store 的内容。
 */
export const useAdminStore = defineStore('admin', () => {
    // --- State (状态) ---
    // 定义 token 状态。使用 `ref` 创建一个响应式的字符串。
    // 初始化时，尝试从 localStorage 获取 'satoken'，如果不存在则为空字符串。
    const token = ref(localStorage.getItem('satoken') || '');

    // 定义 adminInfo 状态。使用 `reactive` 创建一个响应式的对象。
    // 初始化时，尝试从 localStorage 获取 'adminInfo' 并解析。
    // 如果不存在或解析失败，则使用一个包含空字符串的默认对象。
    const adminInfo = reactive(
        JSON.parse(localStorage.getItem('adminInfo') || '{}')
    );


    // --- Actions (动作) ---
    /**
     * 登录成功后调用的 action。
     * @param data - 从登录接口返回的用户数据对象，包含 token 和用户信息。
     */
    function setLoginInfo(data: any) {
        // 更新 store 中的状态
        token.value = data.token;
        adminInfo.id = data.id;
        adminInfo.username = data.username;
        adminInfo.name = data.name;
        adminInfo.avatar = data.avatar;

        // 将数据存入 localStorage，实现持久化存储。
        // `localStorage` 只能存储字符串，所以对象需要用 `JSON.stringify` 转换。
        localStorage.setItem('satoken', data.token);
        localStorage.setItem('adminInfo', JSON.stringify(adminInfo));
    }

    /**
     * 退出登录时调用的 action。
     */
    function clearLoginInfo() {
        // 清空 store 中的状态
        token.value = '';
        adminInfo.id = '';
        adminInfo.username = '';
        adminInfo.name = '';
        adminInfo.avatar = '';

        // 从 localStorage 中移除相关数据
        localStorage.removeItem('satoken');
        localStorage.removeItem('adminInfo');
    }

    // --- Return ---
    // 将 state 和 actions return 出去，这样组件中就可以通过 `useAdminStore()` 访问它们。
    return { token, adminInfo, setLoginInfo, clearLoginInfo };
});
