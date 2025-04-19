import {defineStore} from "pinia";

/**
 * 存储token
 */
export const useTokenStore = defineStore('token', () => {
    const token = ref<string | null>(localStorage.getItem('token') || sessionStorage.getItem('token') || null)
    const setToken = (newToken: string, rememberMe: boolean) => {
        token.value = newToken
        if (rememberMe) {
            localStorage.setItem('token', newToken) // 持久化
            sessionStorage.removeItem('token'); // 清理临时存储
        } else {
            window.sessionStorage.setItem('token', newToken) //临时存储
            localStorage.removeItem('token'); // 清理持久化存储
        }
    }

    const removeToken = () => {
        token.value = null
        localStorage.removeItem('token')
        window.sessionStorage.removeItem('token')
    }

    return {token, setToken, removeToken}
})