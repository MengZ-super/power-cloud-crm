<script setup lang="ts">
import {getTranDataListByPage} from "@/api/transaction/tran.ts";
import type {ITran} from "@/type/tran/tranType.ts";
import {Delete, Edit, View} from "@element-plus/icons-vue";

const tableData = ref<ITran[]>([])
const total = ref(0)
const page = ref(1)
const pageSize = ref(10)

const fetchDataList = async () => {
  const resp = await getTranDataListByPage(1, 10)
  if (resp.code == 200) {
    tableData.value = resp.data.records
    total.value = resp.data.total
  }
}
onMounted(() => {
  fetchDataList()
})
</script>

<template>
  <div class="table-container">
    <el-table
        :data="tableData"
        style="width: 100%"
        stripe
        border
        fit
        size="default"
        highlight-current-row
        v-loading="tableData.length === 0"
        element-loading-text="数据加载中..."
        element-loading-background="rgba(255, 255, 255, 0.8)"
    >
      <el-table-column type="selection" width="55" align="center" fixed/>
      <el-table-column type="index" width="60" align="center" label="序号" fixed/>
      <el-table-column prop="tranNo" label="交易流水号" width="180" align="center"/>
      <el-table-column prop="customer" label="客户" width="120" align="center"/>
      <el-table-column prop="money" label="交易金额" width="120" align="center">
        <template #default="scope">
          <span class="money-cell">¥{{ scope.row.money }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="expectedDate" label="预计成交日期" width="150" align="center"/>
      <el-table-column prop="stage" label="交易阶段" width="120" align="center">
        <template #default="scope">
          <el-tag type="primary">
            {{ scope.row.stage }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column
          prop="description"
          label="交易描述"
          show-overflow-tooltip
          width="200"
          align="center"
      />
      <el-table-column prop="nextContactTime" label="下次联系时间" width="150" align="center"/>
      <el-table-column prop="createBy" label="创建人" width="120" align="center"/>
      <el-table-column prop="createTime" label="创建时间" width="150" align="center"/>
      <el-table-column label="操作" width="240" align="center" fixed="right">
        <template #default="scope">
          <el-button-group class="action-btns">
            <el-button
                type="primary"
                size="small"
                @click="detail(scope.row.id)"
                title="详情"
            >
              <el-icon>
                <View/>
              </el-icon>
            </el-button>
            <el-button
                type="warning"
                size="small"
                @click="handleEdit(scope.row.id)"
                title="修改"
            >
              <el-icon>
                <Edit/>
              </el-icon>
            </el-button>
            <el-button
                type="danger"
                size="small"
                @click="handleDel(scope.row.id)"
                title="删除"
            >
              <el-icon>
                <Delete/>
              </el-icon>
            </el-button>
          </el-button-group>
        </template>
      </el-table-column>
    </el-table>

    <div class="pagination-container">
      <el-pagination
          :current-page="page"
          :page-size="pageSize"
          :page-sizes="[10, 20, 30, 50]"
          :background="true"
          layout="total, sizes, prev, pager, next, jumper"
          :total="total"
          @current-change="fetchDataList"
          @size-change="fetchDataList"
      />
    </div>
  </div>
</template>

<style scoped lang="scss">
.table-container {
  padding: 20px;
  background-color: #fff;
  border-radius: 4px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.pagination-container {
  margin-top: 20px;
  display: flex;
  justify-content: center;
}

.money-cell {
  font-weight: bold;
  color: #f56c6c;
}

.action-btns {
  display: flex;
  justify-content: center;
  gap: 12px;

  .el-button {
    padding: 8px 12px;
    border-radius: 4px;
    transition: all 0.3s ease;
    display: inline-flex;
    align-items: center;

    &:hover {
      transform: translateY(-2px);
      box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
    }

    .el-icon {
      margin-right: 4px;
      font-size: 16px;
    }

    &--primary {
      background-color: #409eff;
      border-color: #409eff;
      color: white;

      &:hover {
        background-color: lighten(#409eff, 5%);
      }
    }

    &--warning {
      background-color: #e6a23c;
      border-color: #e6a23c;
      color: white;

      &:hover {
        background-color: lighten(#e6a23c, 5%);
      }
    }

    &--danger {
      background-color: #f56c6c;
      border-color: #f56c6c;
      color: white;

      &:hover {
        background-color: lighten(#f56c6c, 5%);
      }
    }

    + .el-button {
      margin-left: 0;
    }
  }
}

:deep(.el-table th) {
  background-color: #f5f7fa;
  color: #333;
  font-weight: bold;
}

:deep(.el-table__body tr:hover > td) {
  background-color: #f5f7fa !important;
}

:deep(.el-table--border) {
  border: 1px solid #ebeef5;
}

:deep(.el-table__header-wrapper) {
  border-bottom: 1px solid #ebeef5;
}
</style>
