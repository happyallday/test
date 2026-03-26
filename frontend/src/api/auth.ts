import axios from 'axios'
import type { LoginRequest, LoginResponse, Result } from '@/types'

const request = axios.create({
  baseURL: '/api',
  timeout: 10000
})

request.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token')
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  (error) => {
    return Promise.reject(error)
  }
)

request.interceptors.response.use(
  (response) => {
    return response.data
  },
  (error) => {
    if (error.response?.status === 401) {
      localStorage.removeItem('token')
      window.location.href = '/login'
    }
    return Promise.reject(error)
  }
)

export const login = (data: LoginRequest) => {
  return request.post<Result<LoginResponse>>('/auth/login', data)
}

export const register = (data: { username: string; password: string; nickname: string }) => {
  return request.post<Result>('/auth/register', data)
}

export const getUserInfo = () => {
  return request.get<Result<any>>('/auth/info')
}

export const logout = () => {
  return request.post<Result>('/auth/logout')
}

export const testApi = (permission: string) => {
  return request.post<Result>(`/system/${permission}`)
}

export default request
