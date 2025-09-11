// src/router/userStore.ts
import {createRouter, createWebHistory} from 'vue-router';
import type {RouteRecordRaw} from 'vue-router';
import NProgress from 'nprogress'
import 'nprogress/nprogress.css'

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
        children: [
            {
                path:'',
                name: 'StatisticView',
                component: () => import('@/views/statistic/StatisticView.vue'),
            },
            {
                path: 'user',
                name: 'UserView',
                component: () => import('@/views/user/UserView.vue'),
            },
            {
                path: 'user/:id',
                name: 'UserDetailView',
                component: () => import('@/views/user/UserDetailView.vue'),
            },
            {
                path: 'activity',
                name: 'ActivityView',
                component: () => import('@/views/activity/ActivityView.vue'),
            },
            {
                path: 'activity/:id',
                name: 'ActivityDetailView',
                component: () => import('@/views/activity/ActivityDetailView.vue'),
            },
            {
                path: 'clue',
                name: 'ClueView',
                component: () => import('@/views/clue/ClueView.vue'),
            },
            {
                path:'clue/add',
                name:'AddClueView',
                component:()=>import('@/views/clue/AddClueView.vue')
            },
            {
                path:'clue/details/:id',
                name:'ClueDetailsView',
                component:()=>import('@/views/clue/ClueDetailsView.vue')
            },
            {
                path:'customer',
                name:'CustomerView',
                component:()=>import('@/views//customer/CustomerView.vue')
            },
            {
                path:'customer/:id/:fullName',
                name:'CustomerDetailsView',
                component:()=>import('@/views//customer/CustomerDetailsView.vue')
            },
            {
                path:'tran',
                name:'TransactionView',
                component:()=>import('@/views/tran/TransactionView.vue')
            },
            {
                path:'product',
                name:'ProductView',
                component:()=>import('@/views/product/ProductView.vue')
            },
            {
                path:'dictype',
                name:'DicTypeView',
                component:()=>import('@/views/dict/DicTypeView.vue')
            },
            {
                path:'dicvalue',
                name:'DicValueView',
                component:()=>import('@/views/dict/DicValueView.vue')
            },
            {
                path:'system',
                name:'SystemView',
                component:()=>import('@/views/system/SystemView.vue')
            },
            {
                path:'role',
                name:'RoleView',
                component:()=>import('@/views/role/RoleView.vue')
            },
            {
                path:'personal',
                name:'MyInformationView',
                component:()=>import('@/views/personal/MyInformationView.vue')
            },
        ]
    },

];

const router = createRouter({
    // 路由模式
    history: createWebHistory(import.meta.env.VITE_BROWSER_BASE_URL),
    routes,
});

// 配置NProgress-页面加载条效果
NProgress.configure({
    showSpinner: true, //显示旋转图标
    easing: 'ease',
    speed: 300
})

// 路由跳转前
router.beforeEach((to, from, next) => {
    console.log('to:', to)
    console.log('from:', from)
    console.log('next:', next)
    NProgress.start()
    next()
})

// 路由跳转后
router.afterEach(() => {
    NProgress.done()
})

export default router;