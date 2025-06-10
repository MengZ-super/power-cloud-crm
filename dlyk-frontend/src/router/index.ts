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


        ]
    },
];

const router = createRouter({
    history: createWebHistory(),
    routes,
});

export default router;