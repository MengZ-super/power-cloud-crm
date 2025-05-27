<script setup lang="ts">
// 可以在这里导入需要的组件或逻辑
import {ArrowDown} from "@element-plus/icons-vue";
import {onMounted} from "vue";
import {getUserInfo, userLogout} from "@/api/user/user.ts";
import type {User} from "@/type/user/userType.ts";
import router from "@/router";
import {useTokenStore} from "@/store/userStore.ts";
import {messageTip} from "@/utils/message.ts";

const route = useRoute();
const isCollapse = ref<boolean>(false);
const isRouterAlive = ref<boolean>(true)
const currentRoutePath = ref('')
// Partial<User> 表示 User 接口的所有属性都是可选的。
const user = ref<Partial<User>>({
  name: '',
  loginAct: '',
  loginPwd: '',
  menuPermissionList: [],
})

/**
 * 左侧栏是否折叠
 */
const showMenu = () => {
  isCollapse.value = !isCollapse.value;
  const mainContainer = document.querySelector('.main-container');
  if (mainContainer) {
    mainContainer.classList.toggle('collapsed', isCollapse.value);
  }
};
/**
 * 获取当前路由路径
 * @description 这个方法的作用是获取前面两级路由的路径。那么菜单如果进入的是/dashboard/activity/add单独的页面
 * 它会展开为/dashboard/activity菜单 用户体验良好
 */
const getCurrentRoutePath = () => {
  //   /dashboard/activity/add
  let path = route.path;
  //   [,dashboard, activity, add]
  let arr = path.split("/");
  if (arr.length >= 3) {
    // /dashboard/activity
    currentRoutePath.value = "/" + arr[1] + "/" + arr[2]
  } else {
    currentRoutePath.value = path
  }
}
const fetchUserInfo = async () => {
  // const userInfoStore = useUserInfoStore();
  // userInfoStore.setUserInfo(user.value)
  const res = await getUserInfo();
  user.value = res.data
}
/**
 * 获取当前登录用户的姓名
 */
onMounted(() => {
  fetchUserInfo()
  getCurrentRoutePath()
})
/**
 * 登出
 */
const logout = async () => {
  const res = await userLogout()
  messageTip(res.msg, 'warning')
  useTokenStore().removeToken()
  await router.push('/')
}
/**
 * 导航到首页
 */
const toIndex = () => {
  router.push('/dashboard/')
}
/**
 * 组件通信 提供者
 * reload函数用于刷新路由页面
 */
provide('reload', () => {
  isRouterAlive.value = false
  nextTick(function () {
    isRouterAlive.value = true
  })
})
</script>

<template>
  <el-container class="dashboard-layout">
    <el-aside class="sidebar" :width="isCollapse?'64px':'200px'">
      <button style="width: 100%;" class="top-title" v-if="!isCollapse" @click="toIndex">@动力云客系统</button>
      <el-menu
          active-text-color="#ffd04b"
          background-color="#334157"
          class="el-menu-vertical-demo"
          text-color="#fff"
          style="border-right: solid 0"
          :router="true"
          :collapse="isCollapse"
          :collapse-transition="false"
          :default-active="currentRoutePath"
      >
        <el-sub-menu :index="index.toString()" v-for="(permission,index) in user.menuPermissionList"
                     :key="permission.id">
          <template #title>
            <el-icon>
              <component :is="permission.icon"></component>
            </el-icon>
            <span>{{ permission.name }}</span>
          </template>
          <el-menu-item :index="subPermission.url"
                        v-for="subPermission in permission.subPermissionList"
                        :key="subPermission.id">
            <el-icon>
              <component :is="subPermission.icon"></component>
            </el-icon>
            {{ subPermission.name }}
          </el-menu-item>
        </el-sub-menu>
      </el-menu>
      <!--          开发初期使用写死的菜单 后期改为从数据库读取权限后, 再渲染菜单-->
      <!--          <el-sub-menu index="1">-->
      <!--            <template #title>-->
      <!--              <span>市场活动</span>-->
      <!--            </template>-->
      <!--            <el-menu-item index="/dashboard/activity">活动详情</el-menu-item>-->
      <!--          </el-sub-menu>-->
      <!--          <el-sub-menu index="2">-->
      <!--            <template #title>-->
      <!--              <span>用户管理</span>-->
      <!--            </template>-->
      <!--            <el-menu-item index="/dashboard/user">用户详情</el-menu-item>-->
      <!--          </el-sub-menu>-->
      <!--          <el-sub-menu index="3">-->
      <!--            <template #title>-->
      <!--              <span>线索管理</span>-->
      <!--            </template>-->
      <!--            <el-menu-item index="/dashboard/clue">线索管理</el-menu-item>-->
      <!--          </el-sub-menu>-->
      <!--          <el-sub-menu index="4">-->
      <!--            <template #title>-->
      <!--              <span>客户管理</span>-->
      <!--            </template>-->
      <!--            <el-menu-item index="/dashboard/customer">客户管理</el-menu-item>-->
      <!--          </el-sub-menu>-->
    </el-aside>
    <el-container class="main-container">
      <el-header class="header">
        <div class="header-content">
          <el-icon class="show" @click="showMenu">
            <component :is="isCollapse?'Expand':'Fold'"/>
          </el-icon>
          <el-dropdown class="dash-dropdown">
          <span class="el-dropdown-link">
          {{ user.name || '未登录' }}
          <el-icon class="el-icon--right">
            <arrow-down/>
          </el-icon>
          </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item>我的资料</el-dropdown-item>
                <el-dropdown-item>修改密码</el-dropdown-item>
                <el-dropdown-item @click="logout()">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </el-header>

      <el-main class="content">
        <div class="content-wrapper">
          <!--页面刷新-->
          <router-view v-if="isRouterAlive" :key="route.fullPath"></router-view>
        </div>
      </el-main>

      <el-footer class="footer">
        <div class="footer-content">
          © 2025 版权所有
        </div>
      </el-footer>
    </el-container>
  </el-container>
</template>

<style scoped>
/* 全局隐藏滚动条但保留滚动功能 */
:deep(::-webkit-scrollbar) {
  display: none;
  width: 0;
  height: 0;
}

/* 整体布局 */
.dashboard-layout {
  height: 100vh;
  overflow: hidden; /* 防止外层容器出现滚动条 */
  display: flex; /* 添加flex布局 */
}

/* 侧边栏 - 修改部分 */
.sidebar {
  background-color: black;
  color: #333;
  transition: width 0.3s;
  overflow-y: auto; /* 允许内部滚动 */
  scrollbar-width: none; /* Firefox隐藏滚动条 */
  position: fixed; /* 新增：固定定位 */
  left: 0;
  top: 0;
  bottom: 0;
  z-index: 1000; /* 确保侧边栏在内容之上 */
  height: 100vh; /* 确保占满整个视口高度 */
}

.sidebar::-webkit-scrollbar {
  display: none; /* Chrome/Safari隐藏滚动条 */
}

/* 主容器 - 修改部分 */
.main-container {
  display: flex;
  flex-direction: column;
  min-height: 100vh;
  overflow: hidden; /* 防止滚动条穿透 */
  margin-left: 200px; /* 新增：为侧边栏留出空间 */
  width: calc(100% - 200px); /* 新增：计算剩余宽度 */
  transition: margin-left 0.3s, width 0.3s; /* 新增：过渡效果 */
}

/* 折叠状态下的样式 */
.sidebar.collapsed {
  width: 64px;
}

.main-container.collapsed {
  margin-left: 64px;
  width: calc(100% - 64px);
}

/* 头部 - 保持不变 */
.header {
  height: 60px;
  background-color: #ffffff;
  display: flex;
  align-items: center;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  flex-shrink: 0; /* 防止头部被压缩 */
  position: sticky; /* 新增：头部固定 */
  top: 0;
  z-index: 999; /* 确保在内容之上 */
}

.header-content {
  width: 100%;
  padding: 0 20px;
}

/* 内容区 - 修改部分 */
.content {
  flex: 1;
  padding: 0; /* 移除默认padding */
  background-color: #f5f7fa;
  overflow-y: auto; /* 允许内容滚动 */
  scrollbar-width: none; /* Firefox隐藏滚动条 */
  height: calc(100vh - 110px); /* 新增：计算高度(减去头部和页脚) */
}

.content::-webkit-scrollbar {
  display: none; /* Chrome/Safari隐藏滚动条 */
}

.content-wrapper {
  background-color: white;
  border-radius: 4px;
  padding: 20px;
  min-height: calc(100% - 20px); /* 减去padding */
  margin: 10px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
}

/* 页脚 - 修改部分 */
.footer {
  height: 50px;
  background-color: #e9e9e9;
  display: flex;
  align-items: center;
  justify-content: center;
  border-top: 1px solid #ddd;
  flex-shrink: 0; /* 防止页脚被压缩 */
  position: sticky; /* 新增：页脚固定 */
  bottom: 0;
}

/* 以下原有样式保持不变 */
.footer-content {
  color: #666;
  font-size: 14px;
}

.top-title {
  height: 35px;
  color: white;
  line-height: 35px;
  text-align: center;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 0 10px;
  background-color: #334157;
}

.show {
  cursor: pointer;
}

.dash-dropdown {
  float: right;
}
</style>

<!--<style scoped>-->
<!--/* 全局隐藏滚动条但保留滚动功能 */-->
<!--:deep(::-webkit-scrollbar) {-->
<!--  display: none;-->
<!--  width: 0;-->
<!--  height: 0;-->
<!--}-->

<!--/* 整体布局 */-->
<!--.dashboard-layout {-->
<!--  min-height: 100vh;-->
<!--  overflow: hidden; /* 防止外层容器出现滚动条 */-->
<!--}-->

<!--/* 侧边栏 */-->
<!--.sidebar {-->
<!--  background-color: black;-->
<!--  color: #333;-->
<!--  transition: width 0.3s;-->
<!--  overflow-y: auto; /* 允许内部滚动 */-->
<!--  scrollbar-width: none; /* Firefox隐藏滚动条 */-->
<!--}-->

<!--.sidebar::-webkit-scrollbar {-->
<!--  display: none; /* Chrome/Safari隐藏滚动条 */-->
<!--}-->


<!--/* 主容器 */-->
<!--.main-container {-->
<!--  display: flex;-->
<!--  flex-direction: column;-->
<!--  min-height: 100vh;-->
<!--  overflow: hidden; /* 防止滚动条穿透 */-->
<!--}-->

<!--/* 头部 */-->
<!--.header {-->
<!--  height: 60px;-->
<!--  background-color: #ffffff;-->
<!--  display: flex;-->
<!--  align-items: center;-->
<!--  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);-->
<!--  flex-shrink: 0; /* 防止头部被压缩 */-->
<!--}-->

<!--.header-content {-->
<!--  width: 100%;-->
<!--  padding: 0 20px;-->
<!--}-->

<!--/* 内容区 */-->
<!--.content {-->
<!--  flex: 1;-->
<!--  padding: 0; /* 移除默认padding */-->
<!--  background-color: #f5f7fa;-->
<!--  overflow: auto; /* 允许内容滚动 */-->
<!--  scrollbar-width: none; /* Firefox隐藏滚动条 */-->
<!--}-->

<!--.content::-webkit-scrollbar {-->
<!--  display: none; /* Chrome/Safari隐藏滚动条 */-->
<!--}-->

<!--.content-wrapper {-->
<!--  background-color: white;-->
<!--  border-radius: 4px;-->
<!--  padding: 20px;-->
<!--  min-height: calc(100% - 20px); /* 减去padding */-->
<!--  margin: 10px;-->
<!--  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);-->
<!--}-->

<!--/* 页脚 */-->
<!--.footer {-->
<!--  height: 50px;-->
<!--  background-color: #e9e9e9;-->
<!--  display: flex;-->
<!--  align-items: center;-->
<!--  justify-content: center;-->
<!--  border-top: 1px solid #ddd;-->
<!--  flex-shrink: 0; /* 防止页脚被压缩 */-->
<!--}-->

<!--.footer-content {-->
<!--  color: #666;-->
<!--  font-size: 14px;-->
<!--}-->

<!--.top-title {-->
<!--  height: 35px;-->
<!--  color: white;-->
<!--  line-height: 35px;-->
<!--  text-align: center;-->
<!--  display: flex;-->
<!--  align-items: center;-->
<!--  justify-content: center;-->
<!--  padding: 0 10px;-->
<!--  background-color: #334157;-->
<!--}-->

<!--.show {-->
<!--  cursor: pointer;-->
<!--}-->

<!--.dash-dropdown {-->
<!--  float: right;-->
<!--}-->
<!--</style>-->