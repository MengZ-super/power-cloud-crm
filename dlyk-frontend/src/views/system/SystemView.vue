<script setup>
import {ref, onMounted} from 'vue'
import {getSystemInfoList} from "@/api/system/system.ts";
import {messageTip} from "@/utils/message.js";

// 表格数据状态
const tableData = ref([])
const loading = ref(false)
const pagination = ref({
  current: 1,
  size: 10,
  total: 0
})

// 获取数据
const fetchData = async () => {
  try {
    loading.value = true
    const res = await getSystemInfoList(1, 10)
    tableData.value = res.data.records
    pagination.value.total = res.data.total
  } catch (e) {
    messageTip(e.message, "error")
  } finally {
    loading.value = false
  }
}


// 初始化加载
onMounted(() => {
  fetchData()
})
</script>
<!--todo-->
<template>
  <!-- 系统信息表格 -->
  <el-table
      :data="tableData"
      v-loading="loading"
      border
      stripe
      style="width: 100%"
      @sort-change="handleSortChange"
  >
    <!-- 示例列（根据实际需求调整） -->
    <el-table-column prop="systemCode" label="系统编码" sortable width="120"/>
    <el-table-column prop="name" label="系统名称" width="150">
      <template #default="{ row }">
        <SystemNameCell :data="row"/>
      </template>
    </el-table-column>
    <el-table-column prop="version" label="版本" width="120"/>

    <!-- 状态列 -->
    <el-table-column prop="isopen" label="状态" width="100" align="center">
      <template #default="{ row }">
        <el-tag :type="row.isopen ? 'success' : 'danger'">
          {{ row.isopen ? '运行中' : '维护中' }}
        </el-tag>
      </template>
    </el-table-column>

    <!-- 操作列 -->
    <el-table-column label="操作" width="180" fixed="right">
      <template #default="{ row }">
        <el-button size="small" @click="handleDetail(row)">详情</el-button>
        <el-button type="primary" size="small" @click="handleEdit(row)">
          编辑
        </el-button>
      </template>
    </el-table-column>
  </el-table>

  <!-- 分页器 -->
  <div class="pagination-wrapper">
    <el-pagination
        v-model:current-page="pagination.current"
        v-model:page-size="pagination.size"
        :total="pagination.total"
        @current-change="fetchData"
        layout="total, sizes, prev, pager, next, jumper"
    />
  </div>
</template>


<style scoped>
.pagination-wrapper {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>