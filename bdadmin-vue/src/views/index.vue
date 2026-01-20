<!--
  文件作用:
  后台管理系统的主页面布局框架。
  它定义了经典的 "上-左-右" 布局结构，包含了头部、侧边栏和主内容区域。

  功能:
  1. 引入并展示 Header, LeftMenu, 和 Footer 三个公共组件。
  2. 在主内容区使用 `<router-view />` 来显示子路由对应的页面组件（如欢迎页、管理员列表页等）。
  3. 通过计算属性和事件监听，动态调整主内容区的高度，以适应不同屏幕尺寸，确保 Footer 能正确地"粘在"底部。

  技术栈:
  - Vue 3 (Composition API: reactive, onMounted, onUnmounted)。
  - Element Plus (`el-container`, `el-header`, `el-aside`, `el-main`, `el-footer`)：用于快速搭建布局。
  - Vue Router (`<router-view />`)：用于渲染子路由组件。
  - DOM API (`document.documentElement.clientHeight`, `window.addEventListener`)：用于获取窗口高度和监听窗口大小变化。
-->
<template>
  <div class="common-layout">
    <!-- Element Plus 布局容器 -->
    <el-container>
      <!-- 顶部 Header -->
      <el-header>
        <Header></Header>
      </el-header>

      <el-container>
        <!-- 左侧 Aside (侧边栏) -->
        <el-aside class="pdm-sidebar pdm-sidebar--dark">
          <LeftMenu></LeftMenu>
        </el-aside>

        <!-- 右侧主内容区 -->
        <el-container>
          <!--
            这个 div 是内容区的包装器，我们通过动态绑定 style 来控制其最小高度。
            :style="siteContent.siteContentViewHeight"
          -->
          <div class="pdm-content__wrapper" :style="siteContent.siteContentViewHeight">
            <!-- 主要内容区域 -->
            <el-main class="pdm-content">
              <el-card>
                <!--
                  这是子路由的出口。
                  当 URL 变化时 (例如从 /welcome 到 /admin),
                  Vue Router 会把 WelcomeView.vue 或 List.vue 渲染到这里。
                -->
                <router-view/>
              </el-card>
            </el-main>
            <!-- 底部 Footer -->
            <el-footer>
              <Footer></Footer>
            </el-footer>
          </div>
        </el-container>

      </el-container>
    </el-container>
  </div>
</template>

<script setup lang="ts">
import Header from '../components/Header.vue';
import LeftMenu from "../components/LeftMenu.vue";
import Footer from "@/components/Footer.vue";
import { reactive, onMounted, onUnmounted } from 'vue';

// --- Reactive State for Layout ---
// 使用 reactive 创建一个响应式对象来管理与布局相关的状态。
const siteContent = reactive({
  documentClientHeight: 0, // 存储浏览器窗口的可视高度
  siteContentViewHeight: {} as { minHeight?: string }, // 存储计算后的样式对象
});

// --- Methods ---
/**
 * 计算并设置主内容区域的最小高度。
 */
function loadSiteContentViewHeight() {
  // 1. 获取当前浏览器窗口的可视区域高度。
  siteContent.documentClientHeight = document.documentElement.clientHeight;
  // 2. 计算内容区的最小高度。
  //    这里的 90 是一个经验值，大致等于 Header 的高度 + Main 的一些 padding/margin。
  //    你需要根据你的实际布局和 CSS 来调整这个值。
  let height = siteContent.documentClientHeight - 90;
  // 3. 将计算出的高度包装成一个样式对象，并赋值给响应式状态。
  //    Vue 会自动将这个样式应用到模板中的 `<div>` 上。
  siteContent.siteContentViewHeight = { minHeight: height + "px" };
}

// --- Lifecycle Hooks ---
// onMounted: 组件被挂载到 DOM 后执行。
onMounted(() => {
  // 1. 页面加载时，立即计算一次高度。
  loadSiteContentViewHeight();
  // 2. 添加一个 'resize' 事件监听器到 window 对象。
  //    当用户调整浏览器窗口大小时，`loadSiteContentViewHeight` 函数会被再次调用。
  window.addEventListener('resize', loadSiteContentViewHeight);
});

// onUnmounted: 组件被销毁前执行。
onUnmounted(() => {
  // 移除事件监听器。这是一个非常重要的好习惯，可以防止内存泄漏。
  // 如果不移除，即使组件已经销毁，这个监听器仍然存在，可能会导致问题。
  window.removeEventListener('resize', loadSiteContentViewHeight);
});
</script>

<style lang="less">
// 导入全局样式文件。
// 注意这里没有 `scoped` 属性，意味着这些样式会影响到整个应用。
@import url(../styles/style.less);
</style>
