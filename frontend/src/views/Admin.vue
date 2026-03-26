<template>
  <div class="admin-page">
    <h2>管理员专区</h2>
    
    <el-alert
      title="只有管理员才能访问此页面"
      type="success"
      :closable="false"
      style="margin: 20px 0"
    />
    
    <div class="info-card">
      <el-card>
        <template #header>
          <span>用户权限信息</span>
        </template>
        <p><strong>用户名:</strong> {{ authStore.user?.username }}</p>
        <p><strong>昵称:</strong> {{ authStore.user?.nickname }}</p>
        <p><strong>角色:</strong> {{ authStore.user?.roles?.join(', ') }}</p>
        <p><strong>权限:</strong> {{ authStore.user?.permissions?.join(', ') }}</p>
      </el-card>
    </div>
  </div>
</template>

<script setup lang="ts">
import { useAuthStore } from '@/store/auth'

const authStore = useAuthStore()
</script>

<style scoped>
.admin-page {
  padding: 20px;
}

.info-card {
  max-width: 500px;
  margin-top: 20px;
}

.info-card p {
  margin: 10px 0;
}
</style>
