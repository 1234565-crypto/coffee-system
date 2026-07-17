import { defineStore } from 'pinia'
import { ref } from 'vue'
import Cookies from 'js-cookie'

export const useUserStore = defineStore('user', () => {
  const token = ref(Cookies.get('token') || '')
  const adminInfo = ref(null)

  function setToken(newToken) {
    token.value = newToken
    Cookies.set('token', newToken, { expires: 7 })
  }

  function removeToken() {
    token.value = ''
    Cookies.remove('token')
  }

  function setAdminInfo(info) {
    adminInfo.value = info
  }

  function logout() {
    removeToken()
    adminInfo.value = null
  }

  return {
    token,
    adminInfo,
    setToken,
    removeToken,
    setAdminInfo,
    logout
  }
})