// 用户模块
import type {Permission} from "@/type/permission/permissionType.ts";

export interface User {
    id: number,
    loginAct: string,
    loginPwd: string,
    name: string,
    menuPermissionList: Permission[],
    phone: string
    email: string
    accountNoExpired: number
    credentialsNoExpired: number
    accountNoLocked: number
    accountEnabled: number
    createTime: string
    editTime: string
    lastLoginTime: string
    createUser: string
    editUser: string
}
