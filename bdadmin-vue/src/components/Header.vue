<!--
  文件作用:
  定义后台管理系统的顶部导航栏 (Header)。

  功能:
  1. 显示系统 Logo 和标题。
  2. 显示当前登录用户的名称或用户名。
  3. 提供一个 "退出" 按钮，点击后可以安全退出系统。

  技术栈:
  - Vue 3 (Composition API)。
  - Pinia (`useAdminStore`): 用于获取当前登录的用户信息。
  - Vue Router (`useRouter`): 用于退出后跳转到登录页。
  - Element Plus (`ElMessageBox`, `ElMessage`): 用于显示确认对话框和提示信息。
-->
<template>
  <div class="header">
    <div class="header-menu">
      <!-- 左侧 Logo 和标题 -->
      <div class="header-logo">
        <div class="header-title">BDAdmin后台管理系统</div>
      </div>

      <!-- 右侧用户信息和操作 -->
      <div class="header-rinfo">
        当前用户：
        <!--
          从 Pinia Store 中获取并显示用户信息。
          优先显示姓名(`name`)，如果姓名不存在，则显示用户名(`username`)。
        -->
        <span> {{ adminStore.adminInfo.name || adminStore.adminInfo.username }} </span>

        <span class="header-exit">
          <a @click="handleLogout">退出</a>
        </span>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { useAdminStore } from '@/stores/admin';
import { adminApi } from '@/api/admin-api';
import { useRouter } from 'vue-router';
import { ElMessage, ElMessageBox } from 'element-plus';

// --- Hooks and Stores ---
const router = useRouter();
const adminStore = useAdminStore();

// --- Methods ---
/**
 * 处理退出登录的点击事件。
 */
const handleLogout = () => {
  // 弹出确认框，防止用户误触。
  ElMessageBox.confirm('确定要退出系统吗？', '提示', {
    type: 'warning'
  }).then(async () => {
    try {
      // 1. 调用后端的退出登录接口。
      //    这是一个好习惯，可以让后端有机会处理一些服务端的 session 或 token 注销逻辑。
      await adminApi.logout();
    } catch (e) {
      // 即使后端接口调用失败，我们仍然继续执行前端的清理操作。
      console.error("调用退出接口失败:", e);
    } finally {
      // 2. 清理前端的登录状态。
      //    这会清除 Pinia store 和 localStorage 中的 token 及用户信息。
      adminStore.clearLoginInfo();

      // 3. 提示用户并跳转到登录页面。
      ElMessage.success('退出成功');
      router.push('/login');
    }
  }).catch(() => {
    // 用户点击了“取消”按钮，不做任何操作。
  });
};
</script>

<style lang="less" scoped>
/*
  将样式设为 scoped，确保它们只应用于 Header 组件，
  避免与 `style.less` 中的全局样式冲突或相互影响。
*/
.header {
  width: 100%;
  background-color: #222d32;
  color: #fff;
  position: fixed;
  z-index: 10;
  height: 60px;
  line-height: 60px;
}

.header-menu {
  display: flex;
  justify-content: space-between;
  padding: 0 20px;
}

.header-logo {
  display: flex;
  align-items: center;
}

.header-title {
  font-size: 20px;
  font-weight: bold;
}

.header-rinfo {
  font-size: 14px;
}

.header-exit a {
  color: #fff;
  cursor: pointer;
  margin-left: 20px;
  text-decoration: none;
}

.header-exit a:hover {
  color: #f56c6c; /* 鼠标悬浮时变为红色，提供反馈 */
}
</style>
