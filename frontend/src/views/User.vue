<template>
  <div class="user-manage">
    <h2>用户管理</h2>
    
    <div class="toolbar">
      <el-button 
        type="primary" 
        v-permission="'user:add'"
        @click="handleAdd"
      >
        新增用户
      </el-button>
      <el-button 
        v-permission="'user:list'"
        @click="handleRefresh"
      >
        刷新列表
      </el-button>
    </div>

    <el-table :data="tableData" style="width: 100%; margin-top: 20px" border>
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="username" label="用户名" />
      <el-table-column prop="nickname" label="昵称" />
      <el-table-column prop="status" label="状态">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'danger'">
            {{ row.status === 1 ? '启用' : '禁用' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200">
        <template #default="{ row }">
          <el-button 
            size="small" 
            type="primary" 
            v-permission="'user:edit'"
            @click="handleEdit(row)"
          >
            编辑
          </el-button>
          <el-button 
            size="small" 
            type="danger" 
            v-permission="'user:delete'"
            @click="handleDelete(row)"
          >
            删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 权限组件方式示例 -->
    <div class="permission-demo">
      <h3>权限组件方式示例</h3>
      <permission code="user:add">
        <el-button type="success">我是用组件方式控制的新增按钮</el-button>
      </permission>
      <permission code="admin:access">
        <el-button type="warning">只有管理员可见</el-button>
      </permission>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { testApi } from '@/api/auth'
import Permission from '@/components/Permission.vue'

const tableData = ref([
  { id: 1, username: 'admin', nickname: '管理员', status: 1 },
  { id: 2, username: 'user', nickname: '测试用户', status: 1 }
])

const handleAdd = () => {
  ElMessage.success('新增用户')
}

const handleEdit = (row: any) => {
  ElMessage.success(`编辑用户: ${row.nickname}`)
}

const handleDelete = (row: any) => {
  ElMessageBox.confirm(`确定删除用户 ${row.nickname} 吗?`, '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    ElMessage.success('删除成功')
  })
}

const handleRefresh = () => {
  ElMessage.success('刷新列表')
}
</script>

<style scoped>
.user-manage {
  padding: 20px;
}

.toolbar {
  display: flex;
  gap: 10px;
}

.permission-demo {
  margin-top: 40px;
  padding: 20px;
  background: #f5f5f5;
  border-radius: 4px;
}

.permission-demo h3 {
  margin-bottom: 15px;
}

.permission-demo .el-button {
  margin-right: 10px;
}
</style>
