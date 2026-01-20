<!--
  文件作用:
  管理员（Admin）模块的列表页面。这是后台管理中一个典型的 "CRUD" (增删改查) 页面。

  功能:
  1. 显示一个带查询条件的表单，可以根据姓名、电话等进行筛选。
  2. 使用 `el-table` 展示管理员列表，包含分页功能。
  3. 列表项中包含 "修改" 和 "删除" 操作按钮。
  4. "新增" 按钮可以打开一个弹窗（`AddOrUpdate.vue` 组件）来创建新管理员。
  5. "修改" 按钮可以打开同一个弹窗，并回显当前行的数据进行编辑。
  6. "删除" 按钮会弹出确认框，确认后调用 API 删除数据。
  7. 页面加载时自动获取第一页数据。
  8. 当新增或修改成功后，能够自动刷新列表。

  技术栈:
  - Vue 3 (Composition API: ref, reactive, onMounted)。
  - Element Plus (el-card, el-form, el-table, el-pagination, el-avatar, ElMessageBox)。
  - 父子组件通信:
    - 父 (`List.vue`) 通过 `ref` 调用子 (`AddOrUpdate.vue`) 的 `init` 方法。
    - 子 (`AddOrUpdate.vue`) 通过 `emit` 事件 (`refreshDataList`) 通知父组件刷新列表。
-->
<template>
  <div>
    <!-- 查询表单 -->
    <el-card class="box-card">
      <el-form :inline="true" :model="queryForm">
        <el-form-item label="姓名">
          <el-input v-model="queryForm.name" placeholder="请输入姓名" clearable />
        </el-form-item>
        <el-form-item label="电话">
          <el-input v-model="queryForm.tel" placeholder="请输入电话" clearable />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button type="primary" @click="handleAdd">新增</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 数据表格 -->
    <el-card class="box-card" style="margin-top: 10px">
      <el-table :data="tableData" border style="width: 100%" v-loading="loading">
        <el-table-column prop="id" label="ID" width="80" align="center" />
        <el-table-column prop="username" label="用户名" align="center" />
        <el-table-column label="头像" align="center" width="100">
          <!-- 自定义列模板 -->
          <template #default="scope">
            <el-avatar
              :size="40"
              :src="scope.row.avatar ? (imgBaseUrl + scope.row.avatar) : ''"
            />
          </template>
        </el-table-column>
        <el-table-column prop="name" label="姓名" align="center" />
        <el-table-column prop="sex" label="性别" width="80" align="center" />
        <el-table-column prop="tel" label="电话" align="center" />

        <el-table-column label="操作" width="180" align="center">
          <template #default="scope">
            <el-button link type="primary" size="small" @click="handleEdit(scope.row)">修改</el-button>
            <el-button link type="danger" size="small" @click="handleDelete(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页组件 -->
      <div style="margin-top: 20px; display: flex; justify-content: flex-end;">
        <el-pagination
            v-model:current-page="pagination.pageNum"
            v-model:page-size="pagination.limit"
            :page-sizes="[10, 20, 50]"
            layout="total, sizes, prev, pager, next, jumper"
            :total="total"
            @size-change="getList"
            @current-change="getList"
        />
      </div>
    </el-card>

    <!-- 新增/修改弹窗组件 -->
    <AddOrUpdate ref="addOrUpdateRef" @refreshDataList="getList" />
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue';
import { adminApi } from '@/api/admin-api';
import { ElMessage, ElMessageBox } from 'element-plus';
import AddOrUpdate from './AddOrUpdate.vue';

// --- Reactive State ---
const loading = ref(false);       // 表格加载状态
const tableData = ref([]);        // 表格数据
const total = ref(0);             // 总记录数
const imgBaseUrl = import.meta.env.VITE_APP_API_URL + '/profile/'; // 图片基地址
const addOrUpdateRef = ref();     // AddOrUpdate 组件的引用

// 查询表单的数据模型
const queryForm = reactive({ name: '', tel: '' });

// 分页参数的数据模型
const pagination = reactive({ pageNum: 1, limit: 10 });

// --- Methods ---
// 获取列表数据
const getList = async () => {
  loading.value = true;
  try {
    const res = await adminApi.queryPageList(queryForm, pagination.pageNum, pagination.limit);
    tableData.value = res.data.list;
    total.value = res.data.total;
  } catch (error) {
    console.error(error);
  } finally {
    loading.value = false;
  }
};

// 查询按钮点击事件
const handleSearch = () => {
  pagination.pageNum = 1; // 每次查询都从第一页开始
  getList();
};

// 新增按钮点击事件
const handleAdd = () => {
  // 通过 ref 调用子组件暴露的 init 方法，不传参数表示新增
  addOrUpdateRef.value.init();
};

// 修改按钮点击事件
const handleEdit = (row: any) => {
  // 调用子组件的 init 方法，并传入当前行数据用于回显
  addOrUpdateRef.value.init(row);
};

// 删除按钮点击事件
const handleDelete = (id: number) => {
  ElMessageBox.confirm('确认删除该管理员吗?', '提示', { type: 'warning' })
    .then(async () => {
      await adminApi.delete(id);
      ElMessage.success('删除成功');
      getList(); // 刷新列表
    })
    .catch(() => { /* 用户取消操作 */ });
};

// --- Lifecycle Hooks ---
onMounted(() => {
  getList(); // 组件挂载后立即获取数据
});
</script>
