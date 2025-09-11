import {defineConfig, loadEnv} from "vite";
import vue from "@vitejs/plugin-vue";
import AutoImport from "unplugin-auto-import/vite";
import Components from "unplugin-vue-components/vite";
import {ElementPlusResolver} from "unplugin-vue-components/resolvers";
import {fileURLToPath, URL} from "node:url";
import {createSvgIconsPlugin} from "vite-plugin-svg-icons";
import * as path from "node:path";

export default defineConfig(({mode}) => {
    // 获取环境变量 process.cwd()是获取node的工作目录
    const env = loadEnv(mode, process.cwd());
    return {
        // /dlyk
        base: env.VITE_BROWSER_BASE_URL,
        // 服务器设置
        server: {
            // 代理设置
            proxy: {
                // 拦截 /api 开头的请求
                '/dlyk/api': {
                    // 代理到后端地址 http://127.0.0.1:8090
                    target: env.VITE_API_BASE_URL,
                    // 允许跨域 后端也要配置跨域
                    changeOrigin: true,
                    // 访问后端时去掉 /api
                    rewrite: (path) => path.replace(/^\/dlyk\/api/, ''),
                    // rewrite: (path) => path.replace(new RegExp(`^${env.VITE_API_PREFIX}`), ''),
                },
            },
            hmr: true,// 禁用 HMR 覆盖层，有时能解决奇怪的路由问题
            cors: true,
        },
        plugins: [
            // svg 图标
            createSvgIconsPlugin({
                iconDirs: [path.resolve(process.cwd(), 'src/assets/icons')], // SVG 目录
                symbolId: 'icon-[name]', // 格式示例: icon-home
                inject: 'body-last'
            }),
            vue(),
            AutoImport({
                imports: ["vue", "vue-router"],
                dts: "src/auto-imports.d.ts",
                resolvers: [ElementPlusResolver()],
            }),
            // 自动引入组件
            Components({
                resolvers: [ElementPlusResolver()],
                dirs: ["src/components"],
                dts: "src/components.d.ts",
            }),
        ],
        resolve: {
            // 给./src下设置别名
            alias: {
                "@": fileURLToPath(new URL("./src", import.meta.url)),
                "~": fileURLToPath(new URL("./src", import.meta.url)),
            },
        },
        css: {
            preprocessorOptions: {
                scss: {
                    additionalData: `@use "@/assets/styles/main.scss";` // 引入全局SCSS文件
                }
            }
        },
        build: {
            minify: 'terser',
            terserOptions: {
                compress: {
                    warnings: false,
                    unused: false // 保留未使用的函数
                }
            }
        }
    }
});
