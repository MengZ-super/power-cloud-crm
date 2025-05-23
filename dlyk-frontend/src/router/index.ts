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
            }

        ]
    },
];

const router = createRouter({
    history: createWebHistory(),
    routes,
});

export default router;