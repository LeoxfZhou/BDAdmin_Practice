/**
 * 文件作用:
 * 定义应用的路由规则和导航守卫。
 *
 * 功能:
 * 1. 创建路由实例 (Router Instance)。
 * 2. 配置 URL 路径与 Vue 组件的映射关系 (Routes)。
 * 3. 设置路由模式 (例如 `createWebHistory` 用于 HTML5 History API 模式)。
 * 4. 实现全局前置守卫 (`beforeEach`)，用于在路由跳转前进行权限验证 (如检查登录状态)。
 *
 * 技术栈:
 * - Vue Router: Vue 官方的路由管理器。
 */

// 从 'vue-router' 导入创建路由和历史模式的函数。
import { createRouter, createWebHistory } from 'vue-router'

// 创建路由实例
const router = createRouter({
  /**
   * `history` 配置项定义了路由的模式。
   * `createWebHistory()`: 使用 HTML5 History API 模式。
   *   - URL 看起来更"正常"，例如 `http://localhost:5173/login`。
   *   - 需要后端服务器配合，对于所有前端路由的路径都返回 `index.html`。
   * `import.meta.env.BASE_URL`: 这是 Vite 提供的环境变量，表示应用的基础路径，
   * 通常在 `vite.config.ts` 中配置，默认为 '/'。
   */
  history: createWebHistory(import.meta.env.BASE_URL),

  /**
   * `routes` 是一个数组，包含了所有的路由规则。
   * 每个规则是一个对象，至少包含 `path` 和 `component`。
   */
  routes: [
    {
      path: '/',
      // `redirect` 表示当用户访问根路径 `/` 时，自动跳转到 `/login`。
      redirect: '/login'
    },
    {
      path: '/login',
      name: 'Login',
      // 路由懒加载 (Lazy Loading):
      // `component: () => import(...)` 语法表示该组件只在被访问时才会被加载。
      // 这可以减小初始包的体积，加快首页加载速度。
      component: () => import('../views/Login.vue')
    },
    {
      path: '/index',
      name: 'Index',
      component: () => import('../views/index.vue'),
      // 嵌套路由的重定向: 当访问 `/index` 时，默认显示 `/welcome` 的内容。
      redirect: '/welcome',
      // `children` 定义了嵌套路由。这些子路由的组件将在父组件 (`index.vue`) 的 `<router-view>` 中渲染。
      children: [
        {
          path: '/welcome',
          name: 'welcome',
          component: () => import('../views/WelcomeView.vue')
        },
        {
          path: '/admin',
          name: 'admin',
          component: () => import('../views/admin/List.vue')
        }
      ]
    },
  ],
})

/**
 * 全局前置守卫 (Global Before Guard)。
 * `router.beforeEach` 注册一个回调函数，在每次路由跳转之前都会被调用。
 *
 * 参数:
 * - `to`: Route: 即将要进入的目标路由对象。
 * - `from`: Route: 当前导航正要离开的路由对象。
 * - `next`: Function: 必须调用该方法来 resolve 这个钩子。
 *   - `next()`: 继续跳转到目标路由。
 *   - `next(false)`: 中断当前的导航。
 *   - `next('/login')`: 跳转到一个不同的地址。
 */
router.beforeEach((to, from, next) => {
  // 1. 如果目标路由是登录页，直接放行，无论有没有 token。
  if (to.path === '/login') {
    return next();
  }

  // 2. 从 localStorage 获取 token。
  // localStorage 是浏览器提供的一种持久化存储方式，关闭浏览器后数据依然存在。
  const token = localStorage.getItem('satoken');

  // 3. 如果没有 token，说明用户未登录。
  if (!token) {
    // 强制跳转到登录页。
    return next('/login');
  }

  // 4. 如果有 token，说明用户已登录，允许跳转。
  next();
});

// 导出配置好的路由实例，以便在 `main.ts` 中使用。
export default router
