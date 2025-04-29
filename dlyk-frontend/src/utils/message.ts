import {ElMessageBox} from "element-plus";
import 'element-plus/theme-chalk/el-message.css';
import 'element-plus/theme-chalk/el-message-box.css';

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
        duration: 1200
    })
}

/**
 * 消息弹出框
 * @param msg
 */
export function messageConfirm(msg: string) {
    return ElMessageBox.confirm(
        msg, //提示语
        '系统提醒', //提示的标题
        {
            draggable: true,
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            // 将 msg 作为 HTML 片段处理
            dangerouslyUseHTMLString: true,
        }
    )
}

/**
 * 消息提醒弹出框
 * @param msg
 * @param title
 */
export const messageAlert = (msg: string, title: string) => {
    ElMessageBox.alert(msg, title, {
        // if you want to disable its autofocus
        // autofocus: false,
        confirmButtonText: '确定',
        // callback: (action: Action) => {
        //     ElMessage({
        //         type: 'info',
        //         message: `action: ${action}`,
        //     })
        // },
    })
}