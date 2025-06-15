// 用户模块
import type {Permission} from "@/type/permission/permissionType.ts";

export interface User {
    id?: number,
    loginAct?: string,
    loginPwd?: string,
    name?: string,
    /**
     * 菜单权限
     */
    menuPermissionList?: Permission[] | [],
    /**
     * 功能权限
     */
    permissionList?: Permission[] | [],
    phone?: string
    email?: string
    accountNoExpired?: number
    credentialsNoExpired?: number
    accountNoLocked?: number
    accountEnabled?: number
    createTime?: string
    editTime?: string
    lastLoginTime?: string
    createUser?: string
    editUser?: string
}

export interface IPassword {
    oldPassword: string,
    newPassword: string,
    confirmPassword: string
}
