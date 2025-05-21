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
    const userInfo = ref<User | null>();

    const setUserInfo = (data: any) => {
        userInfo.value = data
    }
    const getUserInfo = async () => {
        return userInfo.value
    }

    // 添加权限检查的安全方法
    // const getPermissionList = () => {
    //     return userInfo.value?.permissionList || []
    // }

    const removeUserInfo = () => {
        userInfo.value = null
    }

    return {userInfo, setUserInfo, getUserInfo, removeUserInfo}
})