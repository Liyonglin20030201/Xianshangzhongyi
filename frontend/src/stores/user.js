import { defineStore } from 'pinia'
import { ref, computed } from 'vue'

export const useUserStore = defineStore('user', () => {
  const token = ref(localStorage.getItem('token') || '')
  const adminInfo = ref(JSON.parse(localStorage.getItem('adminInfo') || '{}'))

  const isLoggedIn = computed(() => !!token.value)

  function setToken(newToken) {
    token.value = newToken
    localStorage.setItem('token', newToken)
  }

  function setAdminInfo(info) {
    adminInfo.value = info
    localStorage.setItem('adminInfo', JSON.stringify(info))
  }

  function logout() {
    token.value = ''
    adminInfo.value = {}
    localStorage.removeItem('token')
    localStorage.removeItem('adminInfo')
  }

  return {
    token,
    adminInfo,
    isLoggedIn,
    setToken,
    setAdminInfo,
    logout
  }
})
