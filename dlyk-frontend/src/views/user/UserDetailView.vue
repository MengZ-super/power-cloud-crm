<script setup lang="ts">
import {computed, onMounted} from "vue";
import {getUserById} from "@/api/user/user.ts";
import type {User} from "@/type/user/userType.ts";
import router from "@/router";
import SvgIcon from "@/components/SvgIcon.vue";

interface CardItem {
  label: string;
  value: string | number | undefined;
}

const userDetail = ref<User>({
  id: 0,
  loginAct: "",
  loginPwd: "",
  name: "",
  menuPermissionList: [],
  phone: "",
  email: "",
  accountNoExpired: 0,
  credentialsNoExpired: 0,
  accountNoLocked: 0,
  accountEnabled: 0,
  createTime: "",
  editTime: "",
  lastLoginTime: "",
  createUser: '',
  editUser: ''
})

const route = useRoute();

onMounted(async () => {
  // 从路由参数中获取id 默认string 类型
  const id = Number(route.params.id);
  const response = await getUserById(id);
  userDetail.value = response.data
})

const cardItems = computed<CardItem[]>(() => [
  {label: '用户编号', value: userDetail.value.id},
  {label: '账号', value: userDetail.value.loginAct},
  {label: '姓名', value: userDetail.value.name},
  {label: '手机', value: userDetail.value.phone},
  {label: '邮箱', value: userDetail.value.email},
  {
    label: '账号未过期',
    value: userDetail.value.accountNoExpired === 1 ? '是' : '否'
  },
  {
    label: '密码未过期',
    value: userDetail.value.credentialsNoExpired === 1 ? '是' : '否'
  },
  {
    label: '账号未锁定',
    value: userDetail.value.accountNoLocked === 1 ? '是' : '否'
  },
  {
    label: '账号是否启用',
    value: userDetail.value.accountEnabled === 1 ? '是' : '否'
  },
  {label: '创建时间', value: userDetail.value.createTime},
  {label: '创建人', value: userDetail.value.createUser || '--'},
  {label: '编辑时间', value: userDetail.value.editTime},
  {label: '编辑人', value: userDetail.value.editUser || '--'},
  {label: '最近登录时间', value: userDetail.value.lastLoginTime}
]);

const goBack = () => {
  router.back()
}
</script>

<template>
  <div>
    <el-card style="width: 90%" shadow="hover" class="user-card">
      <div slot="header" class="card-header">
        <span class="header-title">用户详细信息</span>
        <SvgIcon name="close" size="24" color="#1296db" @click="goBack"/>
      </div>
      <div class="card-content">
        <el-row :gutter="20">  <!-- gutter 表示列间距（单位：px） -->
          <el-col
              :span="12"
              :key="index"
              v-for="(item,index) in cardItems">
            <div class="card-item">
              <span class="item-label">{{ item.label }}</span>
              <span class="item-value">{{ item.value }}</span>
            </div>
          </el-col>
        </el-row>
      </div>
    </el-card>

  </div>
</template>

<style scoped>
.user-card {
  max-width: 900px;
  margin: 20px auto;
  border-radius: 8px;
  transition: all 0.3s ease;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.header-title {
  font-weight: bold;
  font-size: 16px;
}

.card-content {
  padding: 10px 20px;
}

.card-item {
  margin-bottom: 15px;
  padding: 8px 0;
  border-bottom: 1px dashed #eee;
  display: flex;
}


.item-label {
  color: var(--el-text-color-secondary);
  font-weight: 500;
  min-width: 120px;
  flex-shrink: 0;
}

.item-value {
  color: var(--el-text-color-primary);
  word-break: break-all;
}

@media (max-width: 768px) {
  .card-item {
    flex-direction: column;
  }

  .item-label {
    margin-bottom: 4px;
  }
}
</style>