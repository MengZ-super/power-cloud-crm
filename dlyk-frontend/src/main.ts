import "virtual:svg-icons-register";
import {createApp} from "vue";
import ElementPlus from "element-plus";
import App from "./App.vue";
import router from "@/router";
import * as ElementPlusIconsVue from '@element-plus/icons-vue'
// 全局注册 element-plus 图标
import {createPinia} from 'pinia'
// 自定义Svg图标组件
import SvgIcon from "@/components/SvgIcon.vue";
// ElementPlus国际化配置
import zhCn from 'element-plus/es/locale/lang/zh-cn'
import {getUserInfo} from "@/api/user/user.ts";
// Pinia
const pinia = createPinia()
const app = createApp(App);
// 全局注册 element-plus 图标
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
    app.component(key, component)
}
app.component("SvgIcon", SvgIcon)

// 全局自定义指令——用户权限控制
//el：指令所绑定到的页面dom元素。这可以用于直接操作DOM。
//binding：是一个对象，里面包含很多属性，重点看value属性：传递给指令的值。我们传的是 clue:delete 这个值
app.directive("hasPermission", {
    async mounted(el, binding) {
        // const userInfoStore = useUserInfoStore()
        // const user = userInfoStore.getUserInfo();
        // todo 发送了多次重复请求 需优化
        const res = await getUserInfo();
        const user = res.data;
        // 用户用户的功能权限
        let permissionList = user?.permissionList || [];
        // console.log("权限", permissionList)
        let flag = false;
        // 如果遍历数组 更适合用of
        for (let i = 0; i < permissionList.length; i++) {
            if (permissionList[i] == binding.value) {
                flag = true;
                // console.log("权限", i, permissionList[i], 'flag', flag)
                break;
            }
        }
        // 如果没有权限则把DOM元素删除，而不是简单的隐藏
        if (!flag) {
            el.parentNode && el.parentNode.removeChild(el);
        }

    }
})
app.use(ElementPlus, {size: "small", zIndex: 3000, locale: zhCn});
app.use(router)
app.use(pinia)
app.mount("#app");
