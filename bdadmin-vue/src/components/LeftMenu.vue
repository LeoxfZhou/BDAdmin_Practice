<!--
  文件作用:
  定义后台管理系统的左侧导航菜单。

  功能:
  1. 使用 Element Plus 的 `el-menu` 组件来构建一个可折叠的、具有层级结构的菜单。
  2. 菜单项与 Vue Router 的路由名称 (name) 相关联。
  3. 点击菜单项时，通过 `router.push` 跳转到对应的页面。
  4. 当前激活的菜单项会高亮显示，`default-active` 属性绑定了当前路由的名称，实现了这个功能。

  技术栈:
  - Vue 3 (Composition API)。
  - Element Plus (`el-menu`, `el-sub-menu`, `el-menu-item`, `el-icon`)。
  - Vue Router (`$route`, `$router`):
    - `$route`: 一个响应式对象，包含了当前激活路由的信息 (如 path, name, params)。我们在模板中用它来设置 `default-active`。
    - `$router`: 路由器实例，包含了导航方法 (如 push, replace)。我们在模板中用它来触**发**跳转。
-->
<template>
  <div class="pdm-sidebar__inner">
    <!--
      el-menu: Element Plus 的菜单组件。
      - `:default-active="$route.name"`: 核心功能。将当前激活菜单的 index 与当前路由的 name 绑定。
        当路由切换时，菜单的高亮状态会自动更新。
      - `background-color`, `active-text-color`, `text-color`: 配置菜单的颜色。
      - `:unique-opened="true"`: 保证同时只有一个子菜单是展开状态。
    -->
    <el-menu
        :default-active="$route.name"
        class="pdm-sidebar__menu"
        background-color="#263238"
        active-text-color="#fff"
        text-color="#8a979e"
        :unique-opened="true"
    >
      <!--
        el-menu-item: 一个具体的菜单项。
        - `index="welcome"`: 菜单项的唯一标识，需要与 `:default-active` 的值对应。
        - `@click="$router.push({ name: 'welcome' })"`: 点击时，通过路由名称跳转到 'welcome' 路由。
      -->
      <el-menu-item index="welcome" @click="$router.push({ name: 'welcome' })">
        <el-icon><HomeFilled /></el-icon>
        <span slot="title">首页</span>
      </el-menu-item>

      <!--
        el-sub-menu: 一个包含子菜单的菜单项。
        - `index="system"`: 子菜单的唯一标识。
      -->
      <el-sub-menu index="system">
        <template #title>
          <el-icon><Setting /></el-icon>
          <span slot="title">系统管理</span>
        </template>

        <!-- 子菜单项 -->
        <el-menu-item index="admin" @click="$router.push({ name: 'admin' })">
          <el-icon><User /></el-icon>
          <span slot="title">管理员列表</span>
        </el-menu-item>
        <!-- 这里可以继续添加更多的子菜单项 -->
      </el-sub-menu>

    </el-menu>
  </div>
</template>

<script lang="ts" setup>
// 从 Element Plus 的图标库中导入需要用到的图标组件。
// 这些图标已经在 `main.ts` 中被全局注册，但在这里导入可以获得更好的类型提示和代码可读性。
import {
  HomeFilled,
  Setting,
  User
} from '@element-plus/icons-vue'
</script>

<style scoped>
/*
  这里的样式可以保持为空，因为菜单的样式主要由 `style.less` 中的全局样式
  `.pdm-sidebar__inner` 和 `.pdm-sidebar__menu` 控制。
  如果需要对此组件进行特殊的样式微调，可以在这里添加。
*/
</style>
