import { createApp } from "vue";
import ElementPlus from "element-plus";
import App from "./App.vue";
import router from "@/router";
import * as ElementPlusIconsVue from '@element-plus/icons-vue'
// 全局注册 element-plus 图标
import { createPinia } from 'pinia'
const pinia = createPinia()
const app = createApp(App);
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
    app.component(key, component)
}
app.use(ElementPlus, { size: "small", zIndex: 3000 });
app.use(router)
app.use(pinia)
app.mount("#app");
