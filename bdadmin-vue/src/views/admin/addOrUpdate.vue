<!--
  文件作用:
  一个可复用的弹窗组件，用于新增或修改管理员信息。
  它被父组件 `List.vue` 引用和控制。

  功能:
  1. 以弹窗（`el-dialog`）形式展示一个表单。
  2. 弹窗标题根据操作类型（新增/修改）动态变化。
  3. 暴露一个 `init` 方法给父组件调用，用于打开弹窗并回显数据（如果是修改操作）。
  4. 包含表单校验功能。
  5. 包含头像上传功能 (`el-upload`)，包括预览、格式和大小校验。
  6. 点击“确定”后，根据 `dataForm.id` 是否存在来调用新增或修改的 API。
  7. 操作成功后，触发 `refreshDataList` 事件通知父组件刷新列表，并关闭弹窗。

  技术栈:
  - Vue 3 (Composition API: ref, reactive, nextTick, defineEmits, defineExpose)。
  - Element Plus (el-dialog, el-form, el-input, el-select, el-upload, ElMessage)。
  - 父子组件通信:
    - `defineExpose`: 向父组件暴露 `init` 方法。
    - `defineEmits`: 定义 `refreshDataList` 事件，用于通知父组件。
-->
<template>
  <el-dialog
      v-model="visible"
      :title="!dataForm.id ? '新增管理员' : '修改管理员'"
      :close-on-click-modal="false"
      width="500px"
      @close="handleClose"
  >
    <el-form
        ref="dataFormRef"
        :model="dataForm"
        :rules="dataRule"
        label-width="80px"
        status-icon
    >
      <el-form-item label="用户名" prop="username">
        <!-- 修改时用户名不可编辑 -->
        <el-input v-model="dataForm.username" placeholder="请输入用户名" :disabled="!!dataForm.id" />
      </el-form-item>

      <el-form-item label="密码" prop="userpwd">
        <el-input v-model="dataForm.userpwd" type="password" placeholder="请输入密码" show-password />
      </el-form-item>

      <el-form-item label="姓名" prop="name">
        <el-input v-model="dataForm.name" placeholder="请输入姓名" />
      </el-form-item>

      <el-form-item label="性别" prop="sex">
        <el-select v-model="dataForm.sex" placeholder="请选择性别" style="width: 100%">
          <el-option label="男" value="男" />
          <el-option label="女" value="女" />
        </el-select>
      </el-form-item>

      <!-- 头像上传 -->
      <el-form-item label="头像" prop="avatar">
        <el-upload
            class="avatar-uploader"
            :action="uploadUrl"
            :show-file-list="false"
            :on-success="handleAvatarSuccess"
            :before-upload="beforeAvatarUpload"
            :headers="headerObj"
        >
          <img v-if="dataForm.avatar" :src="imgBaseUrl + dataForm.avatar" class="avatar" />
          <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
        </el-upload>
      </el-form-item>

      <el-form-item label="电话" prop="tel">
        <el-input v-model="dataForm.tel" placeholder="请输入电话" />
      </el-form-item>
    </el-form>

    <template #footer>
      <span class="dialog-footer">
        <el-button @click="visible = false">取消</el-button>
        <el-button type="primary" @click="submitForm" :loading="loading">确定</el-button>
      </span>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref, reactive, nextTick } from 'vue';
import { adminApi } from '@/api/admin-api';
import { ElMessage } from 'element-plus';
import { Plus } from '@element-plus/icons-vue';

// --- 父子组件通信 ---
// 定义 `refreshDataList` 事件，当新增/修改成功后，会触发此事件通知父组件。
const emit = defineEmits(['refreshDataList']);

// --- 文件上传相关配置 ---
const uploadUrl = import.meta.env.VITE_APP_API_URL + '/common/upload';
const imgBaseUrl = import.meta.env.VITE_APP_API_URL + '/profile/';
const headerObj = { satoken: localStorage.getItem('satoken') };

// --- Reactive State ---
const visible = ref(false);     // 控制弹窗的显示与隐藏
const loading = ref(false);     // 控制确定按钮的加载状态
const dataFormRef = ref();      // 表单实例的引用

// 表单数据模型
const dataForm = reactive({
  id: '', username: '', userpwd: '', name: '', sex: '', tel: '', avatar: ''
});

// 表单验证规则
const dataRule = reactive({
  username: [{ required: true, message: '用户名不能为空', trigger: 'blur' }],
  userpwd: [{ required: true, message: '密码不能为空', trigger: 'blur' }],
  name: [{ required: true, message: '姓名不能为空', trigger: 'blur' }],
  sex: [{ required: true, message: '请选择性别', trigger: 'change' }],
  tel: [{ required: true, message: '电话不能为空', trigger: 'blur' }]
});

// --- Methods ---
/**
 * 初始化方法，由父组件调用。
 * @param row - 父组件传递过来的行数据。如果为空，则为新增模式；否则为修改模式。
 */
const init = (row: any) => {
  visible.value = true;
  loading.value = false;

  // `nextTick` 确保在 DOM 更新（弹窗显示）后执行回调。
  nextTick(() => {
    // 重置表单，清除上一次的校验结果和数据。
    dataFormRef.value?.resetFields();

    if (row && row.id) { // 修改模式
      // 将父组件传来的数据回显到表单上。
      Object.assign(dataForm, row);
    } else { // 新增模式
      // 清空表单数据（特别是 id 和 avatar）。
      dataForm.id = '';
      dataForm.avatar = '';
    }
  });
};

// 提交表单
const submitForm = () => {
  dataFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      loading.value = true;
      try {
        // 根据 `dataForm.id` 判断是新增还是修改
        const apiCall = dataForm.id ? adminApi.update(dataForm) : adminApi.add(dataForm);
        await apiCall;
        ElMessage.success(`操作成功`);
        visible.value = false;
        // 触发事件，通知父组件刷新列表
        emit('refreshDataList');
      } catch (error) {
        console.error(error);
      } finally {
        loading.value = false;
      }
    }
  });
};

// 关闭弹窗
const handleClose = () => {
  visible.value = false;
};

// 头像上传成功的回调
const handleAvatarSuccess = (response: any) => {
  // 我们的响应拦截器已经确保了 code === 200
  dataForm.avatar = response.data; // 将后端返回的文件名赋值给表单
  ElMessage.success('头像上传成功');
};

// 头像上传前的校验
const beforeAvatarUpload = (rawFile: any) => {
  const isJpgOrPng = rawFile.type === 'image/jpeg' || rawFile.type === 'image/png';
  const isLt2M = rawFile.size / 1024 / 1024 < 2;

  if (!isJpgOrPng) {
    ElMessage.error('头像必须是 JPG 或 PNG 格式!');
    return false;
  }
  if (!isLt2M) {
    ElMessage.error('头像大小不能超过 2MB!');
    return false;
  }
  return true;
};

// --- Expose ---
// 使用 `defineExpose` 将 `init` 方法暴露出去，这样父组件才能通过 ref 调用它。
defineExpose({ init });
</script>

<style scoped>
.avatar-uploader .avatar {
  width: 100px;
  height: 100px;
  display: block;
  border-radius: 6px;
}
</style>

<style>
/*
  这里不加 `scoped` 是因为需要覆盖 Element Plus 组件的内部样式。
  如果加了 `scoped`，Vue 会给选择器添加一个唯一的属性选择器（如 `[data-v-xxxxxx]`），
  导致无法选中 `el-upload` 的内部元素。
*/
.avatar-uploader .el-upload {
  border: 1px dashed var(--el-border-color);
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: var(--el-transition-duration-fast);
}

.avatar-uploader .el-upload:hover {
  border-color: var(--el-color-primary);
}

.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 100px;
  height: 100px;
  text-align: center;
  line-height: 100px !important; /* 使用 !important 提高优先级 */
}
</style>
