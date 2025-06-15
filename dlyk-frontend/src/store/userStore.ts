import {defineStore} from "pinia";
import type {User} from "@/type/user/userType.ts";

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
/**
 * 存储用户信息
 */
export const useUserInfoStore = defineStore('userInfo', () => {
    // 初始化部分值
    const userInfo = ref<User>({
        id: 0,
        loginAct: '',
        loginPwd: '',
        name: '',
        menuPermissionList: [],
    });

    const setUserInfo = (data: any) => {
        userInfo.value = data
    }
    const getUserInfo = async () => {
        return userInfo.value
    }

    const removeUserInfo = () => {
        userInfo.value = {}
    }

    return {userInfo, setUserInfo, getUserInfo, removeUserInfo}
})