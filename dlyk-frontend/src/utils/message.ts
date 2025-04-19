/**
 * ElementPlus消息提示
 * @param msg
 * @param type
 */
export function messageTip(msg: string, type: any) {
    ElMessage({
        type: type,
        message: msg,
        showClose: true,
        duration: 900
    })
}