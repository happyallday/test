export interface User {
  id: number
  username: string
  nickname: string
  roles: string[]
  permissions: string[]
}

export interface LoginRequest {
  username: string
  password: string
}

export interface LoginResponse {
  token: string
  user: User
}

export interface Result<T = any> {
  code: number
  message: string
  data: T
}
