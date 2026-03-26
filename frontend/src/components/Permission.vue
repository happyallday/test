<template>
  <slot v-if="hasPermission"></slot>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import { useAuthStore } from '@/store/auth'

const props = defineProps<{
  code: string
}>()

const authStore = useAuthStore()

const hasPermission = computed(() => {
  return authStore.hasPermission(props.code)
})
</script>
