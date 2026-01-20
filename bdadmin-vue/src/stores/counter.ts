/**
 * 文件作用:
 * 这是一个 Pinia 的入门示例 store，由脚手架自动生成。
 * 它演示了 Pinia store 的三个核心概念：State, Getters, 和 Actions。
 *
 * 技术栈:
 * - Pinia: Vue 的官方状态管理库。
 * - Vue 3 Composition API (`ref`, `computed`): 用于创建响应式数据和计算属性。
 */

// 从 'vue' 导入 `ref` 和 `computed`。
import { ref, computed } from 'vue'
// 从 'pinia' 导入 `defineStore` 函数。
import { defineStore } from 'pinia'

// 定义并导出 `useCounterStore`。
// 'counter' 是这个 store 的唯一 ID。
export const useCounterStore = defineStore('counter', () => {
  // --- State (状态) ---
  // `count` 是一个响应式的数据，初始值为 0。
  const count = ref(0)

  // --- Getters (计算属性) ---
  // `doubleCount` 是一个计算属性，它的值依赖于 `count`。
  // 当 `count` 发生变化时，`doubleCount` 的值会自动更新。
  const doubleCount = computed(() => count.value * 2)

  // --- Actions (动作) ---
  // `increment` 是一个函数，用于修改 state。
  // 在 Pinia 中，可以直接在 action 中修改 state。
  function increment() {
    count.value++
  }

  // 将 state, getters, 和 actions return 出去，供组件使用。
  return { count, doubleCount, increment }
})
