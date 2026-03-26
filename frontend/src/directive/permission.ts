import type { Directive, DirectiveBinding } from 'vue'
import { useAuthStore } from '@/store/auth'

const permission: Directive = {
  mounted(el: HTMLElement, binding: DirectiveBinding) {
    const authStore = useAuthStore()
    const permission = binding.value

    if (permission && !authStore.hasPermission(permission)) {
      el.parentNode?.removeChild(el)
    }
  },
  updated(el: HTMLElement, binding: DirectiveBinding) {
    const authStore = useAuthStore()
    const permission = binding.value

    if (permission && !authStore.hasPermission(permission)) {
      el.parentNode?.removeChild(el)
    }
  }
}

export default permission
