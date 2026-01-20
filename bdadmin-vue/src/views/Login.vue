<!--
  文件作用:
  实现用户登录界面。这是应用的入口页面之一，用于验证用户身份。

  功能:
  1. 显示用户名、密码和验证码的输入表单。
  2. 从后端获取并显示图形验证码，支持点击刷新。
  3. 对表单输入进行校验。
  4. 调用登录 API，提交用户信息进行验证。
  5. 登录成功后，将用户信息和 Token 存入 Pinia Store 和 localStorage，并跳转到后台主页。
  6. 登录失败后，显示错误提示并刷新验证码。

  技术栈:
  - Vue 3 (Composition API: ref, reactive, onMounted)。
  - Element Plus (el-form, el-input, el-button, el-icon, ElMessage)。
  - Vue Router (`useRouter`): 用于页面跳转。
  - Pinia (`useAdminStore`): 用于状态管理。
  - Axios (通过封装的 api 文件)。
  - Less: CSS 预处理器，用于编写样式。
-->
<template>
  <div class="login-container">
    <div class="login-box">
      <div class="login-title">BDAdmin 系统登录</div>
      <!--
        el-form: Element Plus 的表单组件。
        - `ref="formRef"`: 用于在 <script> 中获取表单实例，调用其方法（如 validate）。
        - `:model="form"`: 绑定表单数据对象。
        - `:rules="rules"`: 绑定表单验证规则。
      -->
      <el-form ref="formRef" :model="form" :rules="rules" size="large">

        <el-form-item prop="username">
          <el-input v-model="form.username" placeholder="请输入用户名">
            <template #prefix><el-icon><User /></el-icon></template>
          </el-input>
        </el-form-item>

        <el-form-item prop="userpwd">
          <el-input v-model="form.userpwd" type="password" placeholder="请输入密码" show-password>
            <template #prefix><el-icon><Lock /></el-icon></template>
          </el-input>
        </el-form-item>

        <el-form-item prop="captchaCode">
          <div class="captcha-box">
            <el-input v-model="form.captchaCode" placeholder="验证码" style="width: 60%">
              <template #prefix><el-icon><Key /></el-icon></template>
            </el-input>
            <!-- 验证码图片，点击时调用 refreshCaptcha 方法 -->
            <img :src="captchaImg" @click="refreshCaptcha" class="captcha-img" alt="验证码" />
          </div>
        </el-form-item>

        <el-form-item>
          <el-button type="primary" class="login-btn" :loading="loading" @click="handleLogin">
            立即登录
          </el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue';
import { User, Lock, Key } from '@element-plus/icons-vue';
import { commonApi } from '@/api/common-api';
import { adminApi } from '@/api/admin-api';
import { useAdminStore } from '@/stores/admin';
import { useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';

// --- Hooks and Stores ---
const router = useRouter();       // 获取路由实例
const adminStore = useAdminStore(); // 获取 Pinia store 实例

// --- Reactive State ---
const loading = ref(false);     // 控制登录按钮的加载状态
const formRef = ref();          // 表单组件的引用
const captchaImg = ref('');     // 验证码图片的 Base64 字符串

// 表单数据模型
const form = reactive({
  username: '',
  userpwd: '',
  captchaCode: '',
  captchaId: '' // 后端返回的验证码唯一标识
});

// 表单验证规则
const rules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  userpwd: [{ required: true, message: '请输入密码', trigger: 'blur' }],
  captchaCode: [{ required: true, message: '请输入验证码', trigger: 'blur' }]
};

// --- Methods ---
// 刷新验证码
const refreshCaptcha = async () => {
  try {
    const res = await commonApi.getCaptcha();
    // 我们的响应拦截器已经处理了 res.code !== 200 的情况，所以这里可以直接用
    captchaImg.value = res.data.captchaImage;
    form.captchaId = res.data.captchaId; // 保存验证码 ID
  } catch (e) {
    console.error("获取验证码失败:", e);
  }
};

// 处理登录点击事件
const handleLogin = () => {
  // 首先验证表单所有字段是否满足规则
  formRef.value.validate(async (valid: boolean) => {
    if (valid) {
      loading.value = true;
      try {
        const res = await adminApi.login(form);
        // 同样，响应拦截器处理了 code !== 200，这里 res 就是成功的结果
        ElMessage.success('登录成功');
        // 1. 调用 store 的 action 保存用户信息和 token
        adminStore.setLoginInfo(res.data);
        // 2. 跳转到后台主页
        router.push('/index');
      } catch (e) {
        // 如果登录 API 调用失败 (网络错误或业务错误)，刷新验证码
        refreshCaptcha();
        console.error("登录失败:", e);
      } finally {
        // 无论成功或失败，都结束加载状态
        loading.value = false;
      }
    }
  });
};

// --- Lifecycle Hooks ---
// onMounted 会在组件挂载到 DOM 后执行
onMounted(() => {
  // 页面加载时自动获取一次验证码
  refreshCaptcha();
});
</script>

<style scoped lang="less">
.login-container {
  height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  background: linear-gradient(135deg, #2d3a4b 0%, #263238 100%);
}

.login-box {
  width: 400px;
  padding: 40px;
  background: #fff;
  border-radius: 10px;
  box-shadow: 0 0 20px rgba(0, 0, 0, 0.2);
}

.login-title {
  text-align: center;
  font-size: 24px;
  font-weight: bold;
  color: #333;
  margin-bottom: 30px;
}

.captcha-box {
  display: flex;
  justify-content: space-between;
  width: 100%;
}

.captcha-img {
  width: 35%;
  height: 40px;
  cursor: pointer;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
}

.login-btn {
  width: 100%;
  font-size: 16px;
  letter-spacing: 2px;
}
</style>
