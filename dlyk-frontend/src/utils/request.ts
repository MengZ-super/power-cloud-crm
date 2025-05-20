import axios from 'axios';
import type {AxiosInstance, AxiosRequestConfig, AxiosResponse, InternalAxiosRequestConfig} from 'axios';
import {messageTip} from "@/utils/message.ts";
import router from "@/router";
import {useTokenStore} from "@/store/userStore.ts";

// 定义接口返回数据的类型
interface ApiResponse<T = any> {
    code: number;
    message: string;
    data: T;
}

// 创建 axios 实例
const service: AxiosInstance = axios.create({
    baseURL: import.meta.env.VITE_API_PREFIX,// 从环境变量中读取请求前缀 然后vite就会拦截/api的请求，然后代理到后端服务器 非常简单
    timeout: 5000, // 请求超时时间
});

// 请求拦截器
service.interceptors.request.use(
    (config: InternalAxiosRequestConfig) => {
        const token = useTokenStore().token
        // 如果token存在，则添加到请求头中
        if (token) {
            config.headers.Authorization = `${token}`;
        }else {
            console.log('token不存在')
        }
        return config;
    },
    (error) => {
        // 对请求错误做处理
        return Promise.reject(error);
    }
);

// 响应拦截器
service.interceptors.response.use(
    (response: AxiosResponse) => {

        if (response.data.code > 900) {
            messageTip("会话过期,请重新登录", 'warning')
            router.push('/')
            return Promise.reject(response.data)
        }
        return response;
    },
    (error) => {
        // 对响应错误做处理 http状态码
        if (error.response) {
            switch (error.response.status) {
                case 401:
                    // 未授权，跳转到登录页
                    window.location.href = '/login';
                    break;
                case 404:
                    // 资源未找到
                    console.error('资源未找到');
                    break;
                case 500:
                    // 服务器错误
                    console.error('服务器错误');
                    break;
                default:
                    console.error('请求失败', error.message);
            }
        }
        return Promise.reject(error);
    }
);

// 封装通用请求方法 注意
const request = {
    get<T = any>(url: string, config?: AxiosRequestConfig): Promise<T> {
        return service.get<ApiResponse<T>>(url, config).then((res) => res.data as T); // 强制类型断言
    },
    post<T = any>(url: string, data?: any, config?: AxiosRequestConfig): Promise<T> {
        // 其实这里已经拿到了后端的code、message、data
        return service.post<ApiResponse<T>>(url, data, config).then((res) => res.data as T); // 强制类型断言
    },
    put<T = any>(url: string, data?: any, config?: AxiosRequestConfig): Promise<T> {
        return service.put<ApiResponse<T>>(url, data, config).then((res) => res.data as T); // 强制类型断言
    },
    delete<T = any>(url: string, config?: AxiosRequestConfig): Promise<T> {
        return service.delete<ApiResponse<T>>(url, config).then((res) => res.data as T); // 强制类型断言
    },
};
export default request;