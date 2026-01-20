<!--
  文件作用:
  作为用户登录后看到的默认欢迎页面。

  功能:
  1. 显示系统的欢迎标语和 Logo。
  2. 提供一个友好的初始界面。

  技术栈:
  - Vue 3 (Composition API: ref)。
  - `@` 路径别名: Vite/Vue CLI 配置的路径别名，`@` 通常指向 `/src` 目录。
-->
<template>
  <div class="welcome-container">
    <div class="welcome-content">
      <div class="title">欢迎使用 BDAdmin 后台管理系统</div>
      <div class="subtitle">高效 · 简洁 · 易用的企业级开发脚手架</div>
      <!--
        使用 v-if 来决定是否显示图片。
        图片路径使用了 `@` 别名，指向 `src` 目录。
      -->
      <img src="@/assets/welcome.png" alt="welcome" class="welcome-img" v-if="hasImg" />
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue';

// 控制欢迎图片是否显示。
// 如果在 `src/assets` 目录下没有 `welcome.png` 图片，可以将其设置为 `false`，
// 这样页面上就不会出现一个破损的图片链接。
const hasImg = ref(true);
</script>

<style scoped>
/* `scoped` 属性确保这里的样式只对当前组件生效，不会污染其他组件。 */
.welcome-container {
  width: 100%;
  height: 100%;
  background-color: #fff;
  display: flex;
  justify-content: center;
  align-items: center;
  /* 设置一个最小高度，确保即使在 index.vue 计算高度失效的情况下，页面也能有基本的高度。 */
  min-height: 70vh;
}

.welcome-content {
  text-align: center;
}

.title {
  font-size: 34px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 20px;
  letter-spacing: 2px;
}

.subtitle {
  font-size: 18px;
  color: #909399;
  letter-spacing: 1px;
}

.welcome-img {
  margin-top: 40px;
  max-width: 500px; /* 限制图片最大宽度，防止图片过大 */
}
</style>
