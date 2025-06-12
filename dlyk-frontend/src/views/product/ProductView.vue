<script setup lang="ts">
import {Delete, Edit, View} from "@element-plus/icons-vue";
import {getProductDataListByPage} from "@/api/product/product.ts";
import type {IProduct} from "@/type/product/productType.ts";

const tableData = ref<IProduct[]>([])
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)

const fetchDataList = async () => {
  const resp = await getProductDataListByPage(currentPage.value, pageSize.value)
  if (resp.code == 200) {
    tableData.value = resp.data.records
    total.value = resp.data.total || 0 // 确保total有值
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
        table-layout="auto"
        v-loading="tableData.length === 0"
        element-loading-text="数据加载中..."
        element-loading-background="rgba(255, 255, 255, 0.8)"
    >
      <el-table-column type="selection" width="55" align="center" fixed/>
      <el-table-column type="index" width="60" align="center" label="序号" fixed/>
      <el-table-column prop="name" label="产品名称" min-width="180" align="center"/>
      <el-table-column prop="guidePriceS" label="官方指导起始价（万元）" align="center">
        <template #default="scope">
          <!--toFixed方法四舍五入保留n位小数-->
          <span class="money-cell">¥{{ scope.row.guidePriceS?.toFixed(2) }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="guidePriceE" label="官方指导最高价（万元）" align="center">
        <template #default="scope">
          <span class="money-cell">¥{{ scope.row.guidePriceE?.toFixed(2) }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="quotation" label="经销商报价（万元）" align="center">
        <template #default="scope">
          <span class="money-cell">¥{{ scope.row.quotation?.toFixed(2) }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="state" label="状态" width="120" align="center">
        <template #default="scope">
          <el-tag :type="scope.row.state === 0 ? 'success' : 'danger'">
            {{ scope.row.state == 0 ? '在售' : '售罄' }}
          </el-tag>
        </template>
      </el-table-column>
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

    <div class="pagination-container" v-if="total > 0">
      <el-pagination
          v-model:current-page="currentPage"
          v-model:page-size="pageSize"
          :page-sizes="[10, 20, 30, 50]"
          :background="true"
          layout="total, prev, pager, next, jumper"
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
  border-radius: 8px;
  box-shadow: 0 1px 8px rgba(0, 0, 0, 0.08);
}

.pagination-container {
  margin-top: 24px;
  display: flex;
  justify-content: center;
  padding: 12px 0;
  background-color: #f8fafc;
  border-radius: 8px;
}

.money-cell {
  font-weight: bold;
  color: #f56c6c;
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

/* 移除嵌套的 :deep() 结构，改为单独定义 */
:deep(.el-table) {
  th {
    background-color: #f8fafc;
    color: #333;
    font-weight: 600;
    height: 52px;
  }

  td {
    height: 48px;
  }
}

:deep(.el-table__body) tr:hover > td {
  background-color: #f5f7fa !important;
}

:deep(.el-table--border) {
  border: 1px solid #e4e7ed;
  border-radius: 8px;
}

:deep(.el-table__header-wrapper) {
  border-bottom: 1px solid #e4e7ed;
}
</style>
<!--<script setup lang="ts">-->
<!--import {Delete, Edit, View} from "@element-plus/icons-vue";-->
<!--import {getProductDataListByPage} from "@/api/product/product.ts";-->
<!--import type {IProduct} from "@/type/product/productType.ts";-->

<!--const tableData = ref<IProduct[]>([])-->
<!--const fetchDataList = async () => {-->
<!--  const resp = await getProductDataListByPage(1, 10)-->
<!--  if (resp.code == 200) {-->
<!--    tableData.value = resp.data.records-->
<!--  }-->
<!--}-->
<!--onMounted(() => {-->
<!--  fetchDataList()-->
<!--})-->
<!--</script>-->

<!--<template>-->
<!--  <div class="table-container">-->
<!--    <el-table-->
<!--        :data="tableData"-->
<!--        style="width: 100%"-->
<!--        stripe-->
<!--        border-->
<!--        fit-->
<!--        size="default"-->
<!--        highlight-current-row-->
<!--        v-loading="tableData.length === 0"-->
<!--        element-loading-text="数据加载中..."-->
<!--        element-loading-background="rgba(255, 255, 255, 0.8)"-->
<!--    >-->
<!--      <el-table-column type="selection" width="55" align="center" fixed/>-->
<!--      <el-table-column type="index" width="60" align="center" label="序号" fixed/>-->
<!--      <el-table-column prop="name" label="产品名称" width="180" align="center"/>-->
<!--      <el-table-column prop="guidePriceS" label="官方指导起始价（万元）" width="120" align="center"/>-->
<!--      <el-table-column prop="guidePriceE" label="官方指导最高价（万元）" width="120" align="center">-->
<!--        <template #default="scope">-->
<!--          <span class="money-cell">¥{{ scope.row.guidePriceE }}</span>-->
<!--        </template>-->
<!--      </el-table-column>-->
<!--      <el-table-column prop="quotation" label="经销商报价" width="150" align="center"/>-->
<!--      <el-table-column prop="state" label="状态" width="120" align="center">-->
<!--        <template #default="scope">-->
<!--          <el-tag type="primary">-->
<!--            {{ scope.row.state == 0 ? '在售' : '售罄' }}-->
<!--          </el-tag>-->
<!--        </template>-->
<!--      </el-table-column>-->
<!--      <el-table-column label="操作" width="240" align="center" fixed="right">-->
<!--        <template #default="scope">-->
<!--          <el-button-group class="action-btns">-->
<!--            <el-button-->
<!--                type="primary"-->
<!--                size="small"-->
<!--                @click="detail(scope.row.id)"-->
<!--                title="详情"-->
<!--            >-->
<!--              <el-icon>-->
<!--                <View/>-->
<!--              </el-icon>-->
<!--            </el-button>-->
<!--            <el-button-->
<!--                type="warning"-->
<!--                size="small"-->
<!--                @click="handleEdit(scope.row.id)"-->
<!--                title="修改"-->
<!--            >-->
<!--              <el-icon>-->
<!--                <Edit/>-->
<!--              </el-icon>-->
<!--            </el-button>-->
<!--            <el-button-->
<!--                type="danger"-->
<!--                size="small"-->
<!--                @click="handleDel(scope.row.id)"-->
<!--                title="删除"-->
<!--            >-->
<!--              <el-icon>-->
<!--                <Delete/>-->
<!--              </el-icon>-->
<!--            </el-button>-->
<!--          </el-button-group>-->
<!--        </template>-->
<!--      </el-table-column>-->
<!--    </el-table>-->

<!--    <div class="pagination-container">-->
<!--      <el-pagination-->
<!--          :current-page="1"-->
<!--          :page-size="10"-->
<!--          :page-sizes="[10, 20, 30, 50]"-->
<!--          :background="true"-->
<!--          layout="total, sizes, prev, pager, next, jumper"-->
<!--          :total="tableData.length"-->
<!--      />-->
<!--    </div>-->
<!--  </div>-->
<!--</template>-->

<!--<style scoped lang="scss">-->
<!--.table-container {-->
<!--  padding: 20px;-->
<!--  background-color: #fff;-->
<!--  border-radius: 4px;-->
<!--  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);-->
<!--}-->

<!--.pagination-container {-->
<!--  margin-top: 20px;-->
<!--  display: flex;-->
<!--  justify-content: flex-end;-->
<!--}-->

<!--.money-cell {-->
<!--  font-weight: bold;-->
<!--  color: #f56c6c;-->
<!--}-->

<!--.action-btns {-->
<!--  display: flex;-->
<!--  justify-content: center;-->
<!--  gap: 12px;-->

<!--  .el-button {-->
<!--    padding: 8px 12px;-->
<!--    border-radius: 4px;-->
<!--    transition: all 0.3s ease;-->
<!--    display: inline-flex;-->
<!--    align-items: center;-->

<!--    &:hover {-->
<!--      transform: translateY(-2px);-->
<!--      box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);-->
<!--    }-->

<!--    .el-icon {-->
<!--      margin-right: 4px;-->
<!--      font-size: 16px;-->
<!--    }-->

<!--    &&#45;&#45;primary {-->
<!--      background-color: #409eff;-->
<!--      border-color: #409eff;-->
<!--      color: white;-->

<!--      &:hover {-->
<!--        background-color: lighten(#409eff, 5%);-->
<!--      }-->
<!--    }-->

<!--    &&#45;&#45;warning {-->
<!--      background-color: #e6a23c;-->
<!--      border-color: #e6a23c;-->
<!--      color: white;-->

<!--      &:hover {-->
<!--        background-color: lighten(#e6a23c, 5%);-->
<!--      }-->
<!--    }-->

<!--    &&#45;&#45;danger {-->
<!--      background-color: #f56c6c;-->
<!--      border-color: #f56c6c;-->
<!--      color: white;-->

<!--      &:hover {-->
<!--        background-color: lighten(#f56c6c, 5%);-->
<!--      }-->
<!--    }-->

<!--    + .el-button {-->
<!--      margin-left: 0;-->
<!--    }-->
<!--  }-->
<!--}-->

<!--:deep(.el-table th) {-->
<!--  background-color: #f5f7fa;-->
<!--  color: #333;-->
<!--  font-weight: bold;-->
<!--}-->

<!--:deep(.el-table__body tr:hover > td) {-->
<!--  background-color: #f5f7fa !important;-->
<!--}-->

<!--:deep(.el-table&#45;&#45;border) {-->
<!--  border: 1px solid #ebeef5;-->
<!--}-->

<!--:deep(.el-table__header-wrapper) {-->
<!--  border-bottom: 1px solid #ebeef5;-->
<!--}-->
<!--</style>-->
