<script lang="ts" setup>
import {Delete, Edit, View} from "@element-plus/icons-vue";
import type {Pagination} from "@/type/pageType.ts";
import {usePaginationStore} from "@/store/paginationStore.ts";
import type {Clue} from "@/type/clueType.ts";
import {getClueList} from "@/api/clue.ts";

// 分页信息store
const paginationStore = usePaginationStore();
// 分页参数模型
const pagination = ref<Pagination>({
  page: 1,
  pageSize: 10,
  total: 0,
})
const clueTableData = ref<Clue[]>()
const handlePageChange = (page: number) => {
  fetchClueListData(page,pagination.value.pageSize)
}
const fetchClueListData = async (page: number, pageSize: number) => {
  const resp = await getClueList(page, pageSize);
  pagination.value = {
    page: resp.data.currentPage || page,
    pageSize: resp.data.pageSize || pageSize,
    total: resp.data.total || 0
  }
  clueTableData.value = resp.data.records
}
onMounted(async () => {
  await fetchClueListData(1, 10)
})
</script>

<template>
  <el-button-group class="action-buttons">
    <el-button type="primary" size="large" class="action-btn" @click="addClue" v-hasPermission="'clue:add'">录入线索
    </el-button>
    <el-button type="success" size="large" class="action-btn" @click="importExcel" v-hasPermission="'clue:import'">
      导入线索(Excel)
    </el-button>
    <el-button type="danger" size="large" class="action-btn" @click="batchDelClue" v-hasPermission="'clue:delete'">
      批量删除
    </el-button>
  </el-button-group>

  <el-table
      highlight-current-row
      :data="clueTableData"
      stripe
      style="width: 100%"
      @selection-change="handleSelectChange">
    <el-table-column type="selection"/>
    <el-table-column type="index" label="序号" fixed="left" width="60" align="center"/>
    <el-table-column property="owner" label="负责人"/>
    <el-table-column property="activityName" label="所属活动" width="120"/>
    <el-table-column label="姓名">
      <template #default="scope">
        <a href="javascript:" @click="view(scope.row.id)">{{ scope.row.fullName }}</a>
      </template>
    </el-table-column>
    <el-table-column property="appellationName" label="称呼"/>
    <el-table-column property="phone" label="手机"/>
    <el-table-column property="weixin" label="微信"/>
    <el-table-column property="needLoanName" label="是否贷款" width="100"/>
    <el-table-column property="intentionStateName" label="意向状态" width="100"/>
    <el-table-column property="intentionProductName" label="意向产品" width="100"/>
    <el-table-column property="stateName" label="线索状态" width="100"/>
    <el-table-column property="sourceName" label="线索来源" width="100"/>
    <el-table-column property="nextContactTime" label="下次联系时间" width="120" show-overflow-tooltip/>
    <el-table-column label="操作" width="240" align="center" fixed="right">
      <template #default="scope">
        <el-button type="primary" link @click="view(scope.row.id)">
          <el-icon>
            <View/>
          </el-icon>
          详情
        </el-button>
        <el-button type="warning" link @click="handleEdit(scope.row.id)">
          <el-icon>
            <Edit/>
          </el-icon>
          编辑
        </el-button>
        <el-button type="danger" link @click="handleDel(scope.row.id)">
          <el-icon>
            <Delete/>
          </el-icon>
          删除
        </el-button>
      </template>
    </el-table-column>
  </el-table>
  <!--活动列表分页-->
  <div class="pagination-container">
    <el-pagination
        class="custom-pagination"
        background
        size="large"
        layout="prev, pager, next, jumper, total"
        :total="pagination.total"
        :page-size="pagination.pageSize"
        :current-page="pagination.page"
        @prev-click="handlePageChange"
        @next-click="handlePageChange"
        @current-change="handlePageChange"/>
  </div>
</template>

<style lang="scss" scoped>
/* 操作按钮区域 */
.action-buttons {
  margin-bottom: 16px;
  display: flex;
  gap: 12px;

  .action-btn {
    border-radius: 6px;
    font-weight: 500;
    display: inline-flex;
    align-items: center;

    .el-icon {
      margin-right: 6px;
      font-size: 16px;
    }
  }
}

/* 分页样式 */
.pagination-container {
  display: flex;
  justify-content: center;
  margin-top: 24px;
  padding: 16px 0;
}

.custom-pagination {
  :deep(.number),
  :deep(.btn-prev),
  :deep(.btn-next) {
    font-size: 14px;
    min-width: 36px;
    height: 36px;
    line-height: 36px;
    border-radius: 6px;
    margin: 0 4px;
    font-weight: 500;
    color: #606266;

    &:hover {
      color: #409eff;
    }
  }

  :deep(.active) {
    background-color: #409eff !important;
    color: white !important;
  }

  :deep(.el-pagination__jump) {
    .el-input {
      width: 60px;

      .el-input__wrapper {
        border-radius: 6px;
      }
    }
  }

  :deep(.el-pagination__total) {
    font-size: 13px;
    color: #606266;
  }
}
</style>


