// src/router/userStore.ts
import {createRouter, createWebHistory} from 'vue-router';
import type {RouteRecordRaw} from 'vue-router';

const routes: Array<RouteRecordRaw> = [
    {
        path: '/',
        name: 'LoginView',
        component: () => import('@/views/LoginView.vue'),
    },
    {
        path: '/dashboard',
        name: 'Dashboard',
        component: () => import('@/views/Dashboard.vue'),
        redirect: '/dashboard/user',
        children: [
            {
                path: 'user',
                name: 'UserView',
                component: () => import('@/views/UserView.vue'),
                meta: {
                    title: '用户管理',
                },
            },
            {
                // 动态路由
                path: 'user/:id',
                name: 'UserDetailView',
                component: () => import('@/views/UserDetailView.vue'),
            },
            {
                path: 'activity',
                name: 'ActivityView',
                component: () => import('@/views/ActivityView.vue'),
                meta: {
                    title: '活动详情',
                },
            },
        ]
    },
];

const router = createRouter({
    history: createWebHistory(),
    routes,
});

export default router;