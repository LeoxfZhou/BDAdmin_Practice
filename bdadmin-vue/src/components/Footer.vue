<!--
  文件作用:
  定义后台管理系统的底部页脚 (Footer)。

  功能:
  1. 显示版权信息和作者。
  2. 提供相关的链接。

  技术栈:
  - Vue 3 (Composition API)。
  - Less: CSS 预处理器。
-->
<template>
  <div class="footer-container">
    <!-- 版权信息 -->
    <a target="_blank" class="copyright" href="#">
      ©2024 BDAdmin 智能管理系统
    </a>
    <!-- 作者或版本信息 -->
    <a target="_blank" class="author" href="#">
      Powered by Leo Zhou
    </a>
  </div>
</template>

<script setup lang="ts">
// 这个组件非常纯粹，只负责展示，所以 <script> 部分是空的。
// 如果需要动态生成年份，可以引入 dayjs 或使用原生 Date 对象。
// 例如: const currentYear = new Date().getFullYear();
</script>

<style lang="less" scoped>
/*
  `scoped` 确保样式只应用于当前组件。
*/
.footer-container {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 20px; /* 在链接之间创建一个 20px 的间隙 */
  font-size: 14px;
  color: rgba(0, 0, 0, 0.45); /* 使用半透明的黑色作为文本颜色 */
  padding: 10px 0; /* 上下留出一些内边距 */
  height: 40px; /* 给一个固定高度 */
  line-height: 40px;

  a {
    color: rgba(0, 0, 0, 0.45);
    text-decoration: none; /* 去掉下划线 */
    transition: color 0.3s; /* 添加颜色变化的过渡效果 */
  }

  a:hover {
    color: #0a0e14; /* 鼠标悬浮时，颜色变深 */
  }
}
</style>
