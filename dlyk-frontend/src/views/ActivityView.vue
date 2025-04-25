<script lang="ts" setup>

import type {Activity} from "@/type/activityType.ts";
import {Delete, Edit, Plus, View} from "@element-plus/icons-vue";
import {onMounted} from "vue";
import {getActivityList, getActivityOwnerList} from "@/api/activity.ts";
import type {Page} from "@/type/pageType.ts";
// 活动表单数据
const activityForm = ref<Partial<Activity>>({
  owner: '',
  name: '',
  cost: undefined,
  startTime: undefined,
  endTime: undefined,
  createTime: new Date(),
  editTime: new Date(),
})
type SafeData = Omit<Activity, 'id' | 'editTime' | 'createBy' | 'editBy'>;
// 活动表格数据
const activityTableData = ref<SafeData[]>([])
// 分页参数模型
const pagination = ref<Page>({
  page: 1,
  pageSize: 10,
  total: 0,
})
// 负责人选型
const ownerOptions = ref([
  {
    id: 0,
    name: ''
  },
])
// 禁用时间
const disabledDate = (time: Date) => {
  return time.getTime() < Date.now()
}
const onSubmit = () => {
  console.log('submit!')
}
/**
 * 活动列表分页查询
 * @param page
 * @param pageSize
 */
const fetchData = async (page: number, pageSize: number) => {
  const resp = await getActivityList(page, pageSize)
  activityTableData.value = resp.data.records
  pagination.value = {
    page: resp.data.currentPage || page,
    pageSize: resp.data.pageSize || pageSize,
    total: resp.data.total || 0
  }
}
/**
 * 加载负责人列表
 */
const loadOwner = async () => {
  const resp = await getActivityOwnerList()
  // 返回所有负责人
  ownerOptions.value = resp.data
}
/**
 * 处理分页条
 * @param page
 */
const handlePageChange = (page: number) => {
  fetchData(page, pagination.value.pageSize)
}
onMounted(async () => {
  await fetchData(1, 10)
  await loadOwner()
})
</script>
<template>
  <div class="search-form-container">
    <el-form
        :inline="true"
        :model="activityForm"
        class="enhanced-form-inline"
        label-position="top"
    >
      <el-form-item label="负责人" class="form-item-enhanced owner-item">
        <el-select
            v-model="activityForm.owner"
            clearable
            placeholder="请选择负责人"
            class="form-input-enhanced owner-select"
        >
          <el-option
              v-for="item in ownerOptions"
              :key="item.id"
              :label="item.name"
              :value="item.id"
          />
        </el-select>
      </el-form-item>

      <el-form-item label="活动名称" class="form-item-enhanced">
        <el-input
            v-model="activityForm.name"
            placeholder="请输入活动名称"
            class="form-input-enhanced"
        ></el-input>
      </el-form-item>

      <el-form-item label="开始时间" class="form-item-enhanced">
        <el-date-picker
            v-model="activityForm.startTime"
            type="date"
            placeholder="请选择开始时间"
            clearable
            class="form-input-enhanced"
        />
      </el-form-item>

      <el-form-item label="结束时间" class="form-item-enhanced">
        <el-date-picker
            v-model="activityForm.endTime"
            type="date"
            placeholder="请选择结束时间"
            clearable
            class="form-input-enhanced"
        />
      </el-form-item>

      <el-form-item label="活动预算" class="form-item-enhanced">
        <el-input
            v-model="activityForm.cost"
            placeholder="请输入活动预算"
            class="form-input-enhanced"
        />
      </el-form-item>

      <el-form-item label="创建时间" class="form-item-enhanced">
        <el-date-picker
            v-model="activityForm.createTime"
            type="date"
            placeholder="请选择创建时间"
            clearable
            :disabled-date="disabledDate"
            class="form-input-enhanced"
        />
      </el-form-item>

      <el-form-item class="form-button-group">
        <el-button
            type="primary"
            @click="onSubmit"
            class="action-button"
        >搜索
        </el-button>
        <el-button
            @click="resetForm"
            class="action-button reset-button"
            plain
        >重置
        </el-button>
      </el-form-item>
    </el-form>
  </div>

  <div class="action-buttons">
    <el-button type="primary" @click="handleAdd()" size="large" class="action-btn">
      <el-icon>
        <Plus/>
      </el-icon>
      录入市场活动
    </el-button>
    <el-button type="danger" @click="handleBatchDel" size="large" class="action-btn">
      <el-icon>
        <Delete/>
      </el-icon>
      批量删除
    </el-button>
  </div>

  <el-card class="table-card">
    <el-table
        :data="activityTableData"
        stripe
        style="width: 100%"
        @selection-change="handleSelectionChange"
        size="small"
        class="custom-table"
        v-loading="loading"
    >
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column type="index" label="序号" width="60" align="center"/>
      <el-table-column prop="owner" label="负责人" align="center"/>
      <el-table-column prop="name" label="活动名称" show-overflow-tooltip align="center"/>
      <el-table-column prop="startTime" label="开始时间" show-overflow-tooltip align="center"/>
      <el-table-column prop="endTime" label="结束时间" show-overflow-tooltip align="center"/>
      <el-table-column prop="cost" label="活动预算" width="180px" align="center"/>
      <el-table-column prop="createTime" label="创建时间" show-overflow-tooltip align="center"/>
      <el-table-column prop="options" label="操作" width="240" align="center">
        <template #default="scope">
          <el-button link type="primary" size="default" @click="detail(scope.row.id)" class="table-action-btn">
            <el-icon>
              <View/>
            </el-icon>
            详情
          </el-button>
          <el-button link type="warning" size="default" @click="handleEdit(scope.row.id)" class="table-action-btn">
            <el-icon>
              <Edit/>
            </el-icon>
            修改
          </el-button>
          <el-button link type="danger" size="default" @click="handleDel(scope.row.id)" class="table-action-btn">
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
  </el-card>
</template>


<style lang="scss" scoped>
/* 主容器样式 */
.search-form-container {
  padding: 16px 20px;
  background-color: #fff;
  border-radius: 8px;
  margin-bottom: 16px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
  border: 1px solid #ebeef5;

  .enhanced-form-inline {
    display: flex;
    flex-wrap: wrap;
    align-items: flex-start;
    gap: 16px;

    .owner-item {
      /* 确保标签和选择框对齐 */
      :deep(.el-form-item__content) {
        display: flex;
      }

      .owner-select {
        /* 加宽选择框 */
        width: 220px !important;

        /* 确保默认文本完全显示 */
        :deep(.el-input__inner) {
          width: 100%;
          text-overflow: ellipsis;
          overflow: hidden;
          white-space: nowrap;
        }

        /* 下拉框样式 */
        :deep(.el-select__tags) {
          max-width: calc(100% - 32px);
        }
      }
    }

    .form-item-enhanced {
      margin-bottom: 0;
      min-height: 72px;

      :deep(.el-form-item__label) {
        font-size: 13px;
        color: #606266;
        font-weight: 500;
        padding-bottom: 6px;
        display: block;
      }

      .form-input-enhanced {
        :deep(.el-input),
        :deep(.el-select),
        :deep(.el-date-editor) {
          width: 180px;

          .el-input__wrapper {
            border-radius: 6px;
            box-shadow: 0 0 0 1px #dcdfe6;

            &:hover {
              box-shadow: 0 0 0 1px #c0c4cc;
            }

            &.is-focus {
              box-shadow: 0 0 0 1px #409eff !important;
            }
          }
        }
      }
    }

    .form-button-group {
      margin-left: 0 !important;
      align-self: flex-end;
      margin-right: 16px; /* 添加右边距与其他表单项分隔 */

      .action-button {
        min-width: 80px;
        border-radius: 6px;
        font-weight: 500;

        &.reset-button {
          margin-left: 12px;
          background-color: #f5f7fa;
          color: #606266;
        }
      }
    }
  }
}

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

<!--<style lang="scss" scoped>-->

<!--.form-container {-->
<!--  padding: 20px;-->
<!--  background: #fff;-->
<!--  border-radius: 4px;-->
<!--  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);-->

<!--  .uniform-form {-->
<!--    display: flex;-->
<!--    flex-wrap: wrap;-->
<!--    align-items: stretch; // 关键修改点-->
<!--    gap: 16px;-->

<!--    .form-item {-->
<!--      margin: 0;-->
<!--      padding: 4px 0; // 统一垂直间距-->

<!--      :deep(.el-form-item__label) {-->
<!--        height: 22px;-->
<!--        line-height: 22px;-->
<!--        margin-bottom: 6px;-->
<!--        font-size: 13px;-->
<!--        display: block;-->
<!--      }-->

<!--      .form-input {-->
<!--        width: 200px;-->

<!--        // 统一所有输入控件高度-->
<!--        :deep(.el-input__wrapper),-->
<!--        :deep(.el-input__inner),-->
<!--        :deep(.el-date-editor) {-->
<!--          height: 36px;-->
<!--          line-height: 36px;-->
<!--        }-->

<!--        // 统一选择器箭头位置-->
<!--        :deep(.el-select .el-input__suffix) {-->
<!--          line-height: 36px;-->
<!--        }-->
<!--      }-->
<!--    }-->

<!--    .action-group {-->
<!--      display: flex;-->
<!--      align-items: flex-end;-->
<!--      margin-left: auto;-->
<!--      gap: 12px;-->
<!--      height: 62px; // 与表单项高度对齐-->

<!--      .form-btn {-->
<!--        height: 36px;-->
<!--        padding: 0 16px;-->

<!--        &.reset-btn {-->
<!--          background: #f5f7fa;-->
<!--          border-color: #e4e7ed;-->
<!--        }-->
<!--      }-->
<!--    }-->
<!--  }-->
<!--}-->


<!--.table-card {-->
<!--  border-radius: 6px;-->
<!--  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);-->

<!--  :deep(.el-card__body) {-->
<!--    padding: 0;-->
<!--  }-->
<!--}-->

<!--.custom-table {-->
<!--  font-size: 14px;-->

<!--  :deep(.el-table__header) {-->
<!--    th {-->
<!--      background-color: #f8fafc;-->
<!--      color: #333;-->
<!--      font-weight: 500;-->
<!--      padding: 8px 0;-->
<!--    }-->
<!--  }-->

<!--  :deep(.el-table__cell) {-->
<!--    padding: 10px 0;-->
<!--  }-->

<!--  .table-action-btn {-->
<!--    display: inline-flex;-->
<!--    align-items: center;-->
<!--    margin: 0 2px;-->
<!--    padding: 4px 6px;-->
<!--    border-radius: 4px;-->

<!--    .el-icon {-->
<!--      margin-right: 4px;-->
<!--      font-size: 16px;-->
<!--    }-->

<!--    &:hover {-->
<!--      background-color: rgba(64, 158, 255, 0.1);-->
<!--    }-->
<!--  }-->
<!--}-->

<!--.action-buttons {-->
<!--  margin-bottom: 20px;-->
<!--  display: flex;-->
<!--  gap: 12px;-->

<!--  .action-btn {-->
<!--    padding: 12px 20px;-->
<!--    font-weight: 500;-->
<!--    border-radius: 8px;-->
<!--    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);-->

<!--    .el-icon {-->
<!--      margin-right: 6px;-->
<!--    }-->
<!--  }-->
<!--}-->

<!--.pagination-container {-->
<!--  display: flex;-->
<!--  justify-content: center;-->
<!--  margin-top: 24px;-->
<!--}-->

<!--.custom-pagination {-->
<!--  :deep(.number),-->
<!--  :deep(.btn-prev),-->
<!--  :deep(.btn-next) {-->
<!--    font-size: 16px;-->
<!--    min-width: 36px;-->
<!--    height: 36px;-->
<!--    line-height: 36px;-->
<!--    border-radius: 6px;-->
<!--    margin: 0 4px;-->
<!--  }-->
<!--}-->
<!--</style>-->