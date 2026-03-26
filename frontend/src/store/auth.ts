import { defineStore } from 'pinia'
import { ref } from 'vue'
import { login as loginApi, logout as logoutApi, getUserInfo as getUserInfoApi } from '@/api/auth'
import type { User } from '@/types'

export const useAuthStore = defineStore('auth', () => {
  const token = ref<string>('')
  const user = ref<User | null>(null)
  const permissions = ref<string[]>([])

  const login = async (username: string, password: string) => {
    const res = await loginApi({ username, password })
    if (res.code === 200) {
      token.value = res.data.token
      localStorage.setItem('token', res.data.token)
      user.value = res.data.user
      permissions.value = res.data.user.permissions
      return true
    }
    return false
  }

  const logout = async () => {
    await logoutApi()
    token.value = ''
    user.value = null
    permissions.value = []
    localStorage.removeItem('token')
  }

  const getUserInfo = async () => {
    try {
      const res = await getUserInfoApi()
      if (res.code === 200) {
        user.value = res.data
        permissions.value = res.data.permissions
      }
    } catch (error) {
      console.error(error)
    }
  }

  const hasPermission = (permission: string) => {
    return permissions.value.includes(permission)
  }

  return {
    token,
    user,
    permissions,
    login,
    logout,
    getUserInfo,
    hasPermission
  }
}, {
  persist: {
    key: 'auth',
    storage: localStorage,
    paths: ['token', 'user', 'permissions']
  }
})
