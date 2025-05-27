<script lang="ts" setup>
import type {DicType} from "@/type/dic/dicType.ts";
import {getDicTypeDataListByPage} from "@/api/dic/dic.ts";
import {onMounted} from "vue";
import {Delete, Edit, View} from "@element-plus/icons-vue";

const tableData = ref<DicType[]>([])
const total = ref(0)
const page = ref<number>(1)
const pageSize = ref<number>(10)


const fetchDicTypeDataList = async (page: number) => {
  const resp = await getDicTypeDataListByPage(page, 10)
  tableData.value = resp.data.records
  total.value = resp.data.total
}

const handlePageChange = (page: number) => {
  fetchDicTypeDataList(page)
}

onMounted(() => {
  fetchDicTypeDataList(page.value)
})
</script>

<template>
  <div>
    <el-card class="table-card">
      <el-table
          :data="tableData"
          style="width: 100%"
          table-layout="auto"
          stripe
          border
          fit
          size="default"
          highlight-current-row
          v-loading="tableData.length === 0"
          element-loading-text="数据加载中..."
          class="custom-table"
          element-loading-background="rgba(255, 255, 255, 0.8)"
      >
        <el-table-column type="index" align="center" min-width="70" label="序号"/>
        <el-table-column prop="typeCode" label="字典类型代码" align="center"/>
        <el-table-column prop="typeName" label="字典类型名称" align="center"/>
        <el-table-column
            property="remark"
            label="备注"
            width="240"
            show-overflow-tooltip
            align="center"
        />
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
                <span class="btn-text">详情</span>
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
                <span class="btn-text">修改</span>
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
                <span class="btn-text">删除</span>
              </el-button>
            </el-button-group>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    <div class="pagination-container">
      <el-pagination
          v-model::current-page="page"
          v-model:page-size="pageSize"
          :page-sizes="[10, 20, 30, 50]"
          :background="true"
          layout="total, prev, pager, next, jumper"
          :total="total"
          @prev-click="handlePageChange"
          @next-click="handlePageChange"
          @current-change="handlePageChange"
      />
    </div>
  </div>

</template>
<style scoped lang="scss">
/* 表格卡片样式 */
.table-card {
  border-radius: 8px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
  border: 1px solid #ebeef5;

  :deep(.el-card__body) {
    padding: 16px;
  }
}

/* 表格样式 */
.custom-table {
  :deep(.el-table__header) {
    th {
      background-color: #f8fafc !important;
      color: #333;
      font-weight: 600;
      padding: 12px 0;

      .cell {
        font-size: 13px;
      }
    }
  }

  :deep(.el-table__body) {
    tr:hover td {
      background-color: #f5f7fa !important;
    }

    td {
      padding: 12px 0;
      font-size: 13px;
      color: #606266;

      .cell {
        line-height: 1.5;
      }
    }
  }

  /* 操作按钮样式 */
  .table-action-btn {
    display: inline-flex;
    align-items: center;
    margin: 0 4px;
    padding: 6px 8px;
    border-radius: 4px;
    font-size: 13px;
    font-weight: 500;

    .el-icon {
      margin-right: 4px;
      font-size: 16px;
    }

    &:hover {
      background-color: rgba(64, 158, 255, 0.08);
    }

    /* 不同类型按钮颜色 */
    &.el-button--warning {
      color: #e6a23c;

      &:hover {
        background-color: rgba(230, 162, 60, 0.08);
      }
    }

    &.el-button--danger {
      color: #f56c6c;

      &:hover {
        background-color: rgba(245, 108, 108, 0.08);
      }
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

.pagination-container {
  margin-top: 20px;
  display: flex;
  justify-content: center;
}

.action-btns {
  display: flex;
  justify-content: center;
  gap: 8px;

  .el-button {
    padding: 8px 12px;
    border-radius: 6px;
    transition: all 0.2s ease;
    display: inline-flex;
    align-items: center;
    box-shadow: 0 2px 4px rgba(0, 0, 0, 0.05);

    &:hover {
      transform: translateY(-2px);
      box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
    }

    .el-icon {
      margin-right: 6px;
      font-size: 16px;
    }

    .btn-text {
      font-size: 13px;
    }

    &--primary {
      background-color: var(--el-color-primary);
      border-color: var(--el-color-primary);
      color: white;

      &:hover {
        background-color: var(--el-color-primary-light-3);
      }
    }

    &--warning {
      background-color: var(--el-color-warning);
      border-color: var(--el-color-warning);
      color: white;

      &:hover {
        background-color: var(--el-color-warning-light-3);
      }
    }

    &--danger {
      background-color: var(--el-color-danger);
      border-color: var(--el-color-danger);
      color: white;

      &:hover {
        background-color: var(--el-color-danger-light-3);
      }
    }
  }
}
</style>

