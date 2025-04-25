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
// Pinia
const pinia = createPinia()
const app = createApp(App);
// 全局注册 element-plus 图标
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
    app.component(key, component)
}
app.component("SvgIcon", SvgIcon)
app.use(ElementPlus, {size: "small", zIndex: 3000,locale: zhCn});
app.use(router)
app.use(pinia)
app.mount("#app");
