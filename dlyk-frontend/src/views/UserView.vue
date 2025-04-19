<script setup lang="ts">
import {onMounted} from "vue";
import {getUserById, getUserList} from "@/api/user.ts";
import router from "@/router";

const tableData = ref([])

const pagination = ref({
  currentPage: 1,
  pageSize: 10,
  total: 0
})
/**
 * 获取用户列表
 * @param page
 * @param pageSize
 */
const fetchData = async (page: number, pageSize?: number) => {
  const response = await getUserList(page, pageSize);
  tableData.value = response.data.records || []
  pagination.value = {
    currentPage: response.data.currentPage || page,
    pageSize: response.data.pageSize || pageSize,
    total: response.data.total || 0
  }
}
/**
 * 分页查询
 * @param page
 */
// 分页函数(current这个参数是ele-plus组件传过来，就是传的当前页)
const handlePageChange = (page: number) => {
  fetchData(page)
}
/**
 * 用户详情
 * @param id
 */
const detail = (id: number) => {
  router.push('/dashboard/user/' + id)
  console.log('id='+id)
}
/**
 * 编辑用户
 * @param id
 */
const edit = (id: number) => {

}
/**
 * 删除用户
 * @param id
 */
const del = (id: number) => {

}
const handleSelectionChange = () => {

}
onMounted(async () => {
  await fetchData(1, 10)
})
</script>

<template>
  <div>
    <!--    todo -->
    <el-button type="primary" @click="addUserInfo()">新增用户</el-button>
    <el-button type="danger" @click="deleteUserInfo()">批量删除</el-button>
    <el-table :data="tableData" stripe style="width: 100%"
              @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55"/>
      <el-table-column type="index" label="序号" width="60"/>
      <el-table-column prop="loginAct" label="账号"/>
      <el-table-column prop="name" label="姓名" show-overflow-tooltip/>
      <el-table-column prop="phone" label="手机" show-overflow-tooltip/>
      <el-table-column prop="email" label="邮箱" show-overflow-tooltip/>
      <el-table-column prop="createTime" label="创建时间" show-overflow-tooltip/>
      <el-table-column prop="operation" label="操作" show-overflow-tooltip>
        <!--  插槽 比喻为一个插座的插口 各种设备可以接入使用    -->
        <template #default="scope">
          <el-button link type="primary" size="small" @click="detail(scope.row.id)">
            详情
          </el-button>
          <el-button link type="warning" size="small" @click="edit(scope.row.id)">修改</el-button>
          <el-button link type="danger" size="small" @click="del(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination
        background
        layout="prev, pager, next"
        :total="pagination.total"
        :page-size="pagination.pageSize"
        :current-page="pagination.currentPage"
        @prev-click="handlePageChange"
        @next-click="handlePageChange"
        @current-change="handlePageChange"/>
  </div>
</template>

<style scoped>
.el-table {
  margin-top: 12px;
}

.el-pagination {
  margin-top: 12px;
}
</style>