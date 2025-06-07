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
const preserveExpanded = ref(false)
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
<template>
  <!-- 添加外层容器控制整体宽度 -->
  <div class="table-container">
    <!-- 系统信息表格 -->
    <el-table
        :data="tableData"
        v-loading="loading"
        border
        stripe
        class="custom-table"
        @sort-change="handleSortChange"
        :preserve-expanded-content="preserveExpanded"
    >
      <!-- 展开行内容 -->
      <el-table-column type="expand">
        <template #default="props">
          <div class="expand-content">
            <p><span class="label">系统描述:</span> {{ props.row.description || '暂无描述' }}</p>
            <p><span class="label">联系电话:</span> {{ props.row.tel || '未提供' }}</p>
            <p><span class="label">微信:</span> {{ props.row.weixin || '未提供' }}</p>
            <p><span class="label">邮箱:</span> {{ props.row.email || '未提供' }}</p>
            <p><span class="label">公司地址:</span> {{ props.row.address || '未提供' }}</p>
            <p v-if="props.row.isopen === 'false'">
              <span class="label">维护信息:</span> {{ props.row.closemsg || '暂无维护信息' }}
            </p>
          </div>
        </template>
      </el-table-column>

      <!-- 系统编码列 -->
      <el-table-column prop="systemCode" label="系统编码" sortable align="center"/>

      <!-- 系统名称列 -->
      <el-table-column prop="name" label="系统名称" width="150">
        <template #default="{ row }">
          <span class="system-name">{{ row.name }}</span>
        </template>
      </el-table-column>

      <!-- 官网列 -->
      <el-table-column prop="site" label="官网" width="220" align="center">
        <template #default="{ row }">
          <el-link
              v-if="row.site"
              type="primary"
              :href="row.site.startsWith('http') ? row.site : `http://${row.site}`"
              target="_blank"
              class="website-link"
          >
            {{ row.site.replace(/^https?:\/\//, '') }}
          </el-link>
          <span v-else class="no-data">未提供</span>
        </template>
      </el-table-column>

      <!-- Logo列 -->
      <el-table-column prop="logo" label="Logo" width="120" align="center">
        <template #default="{ row }">
          <el-image
              v-if="row.logo"
              :src="row.logo"
              fit="contain"
              class="logo-image"
              :preview-src-list="[row.logo]"
          />
          <span v-else class="no-data">无Logo</span>
        </template>
      </el-table-column>

      <!-- 状态列 -->
      <el-table-column prop="isopen" label="状态" width="100" align="center">
        <template #default="{ row }">
          <el-tag
              :type="row.isopen === 'true' ? 'success' : 'danger'"
              effect="dark"
              class="status-tag"
          >
            {{ row.isopen === 'true' ? '运行中' : '维护中' }}
          </el-tag>
        </template>
      </el-table-column>

      <!-- 版本列 -->
      <el-table-column prop="version" label="版本" width="150" align="center"/>
    </el-table>

    <!-- 分页器 -->
    <div class="pagination-wrapper">
      <el-pagination
          v-model:current-page="pagination.current"
          v-model:page-size="pagination.size"
          :total="pagination.total"
          @current-change="fetchData"
          layout="total, sizes, prev, pager, next, jumper"
          :page-sizes="[10, 20, 50, 100]"
          class="custom-pagination"
      />
    </div>
  </div>
</template>

<style scoped>
/* 外层容器 */
.table-container {
  width: 100%;
  margin: 0 auto;
  padding: 20px;
  background-color: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

/* 表格样式 */
.custom-table {
  margin-top: 15px;
  font-size: 14px;
}

.custom-table :deep(.el-table__header-wrapper) th {
  background-color: #f5f7fa;
  font-weight: 600;
  color: #333;
}

/* 展开行内容 */
.expand-content {
  padding: 10px 20px;
  line-height: 1.8;
}

.expand-content .label {
  display: inline-block;
  width: 80px;
  font-weight: 500;
  color: #666;
}

/* 系统名称样式 */
.system-name {
  font-weight: 500;
  color: #333;
}

/* 官网链接样式 */
.website-link {
  word-break: break-all;
}

/* Logo图片样式 */
.logo-image {
  width: 60px;
  height: 60px;
  border-radius: 4px;
  object-fit: contain;
  border: 1px solid #eee;
  padding: 2px;
  background-color: #fff;
}

/* 状态标签 */
.status-tag {
  font-weight: 500;
  letter-spacing: 1px;
}

/* 无数据样式 */
.no-data {
  color: #999;
  font-style: italic;
}

/* 分页器样式 */
.pagination-wrapper {
  margin-top: 25px;
  display: flex;
  justify-content: center;
}

.custom-pagination {
  padding: 10px 0;
}
</style>
