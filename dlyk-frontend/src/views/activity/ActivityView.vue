<script lang="ts" setup>

import type {Activity, SearchActivity} from "@/type/activity/activityType.ts";
import {Delete, Edit, Plus, View} from "@element-plus/icons-vue";
import {onMounted} from "vue";
import {
  addActivity, deleteActivity,
  deleteBatchActivity,
  editActivity,
  getActivityById,
  getActivityList,
  getActivityOwnerList
} from "@/api/actvity/activity.ts";
import type {Pagination} from "@/type/pageType.ts";
import type {FormInstance, FormRules} from "element-plus";
import {cloneDeep} from 'lodash';
import {messageAlert, messageConfirm, messageTip} from "@/utils/message.ts";
import router from "@/router";
import {usePaginationStore} from "@/store/paginationStore.ts";

// ==================== 1. 类型定义 ====================

// 活动表格只需要少数字段 排除少数字段
type SafeData = Omit<Activity, 'editTime' | 'createBy' | 'editBy'>;

// ==================== 2. 状态管理 ====================
// 分页信息store
const paginationStore = usePaginationStore();
// 表单引用对象
const ruleFormRef = ref<FormInstance>()
// 活动表单数据
const activityForm = ref<Partial<Activity>>({
  owner: '',
  ownerId: undefined,
  name: '',
  cost: undefined,
  startTime: undefined,
  endTime: undefined,
  createTime: undefined,
  editTime: undefined,
  description: ''
})
// 活动表单数据 深拷贝-用于新增和编辑活动对话框
const activityDialogForm = ref<Partial<Activity>>(cloneDeep(activityForm.value))

// 活动表格数据
const activityTableData = ref<SafeData[]>([])
// 分页参数模型
const pagination = ref<Pagination>({
  page: 1,
  pageSize: 10,
  total: 0,
})
// 负责人选项
const ownerOptions = ref([
  {
    id: 0,
    name: ''
  },
])
// 表单校验规则
const rules = ref<FormRules<Activity>>({
  cost: [
    {
      required: false,
      pattern: /^[0-9]+(\.[0-9]{2})?$/,
      message: '活动预算必须为数字值',
      trigger: 'blur'
    }
  ],
  startTime: [
    {
      required: true,
      message: '活动开始时间不能为空',
      trigger: 'blur'
    }
  ],
  endTime: [
    {
      required: true,
      message: '活动结束时间不能为空',
      trigger: 'blur'
    }
  ],
  name: [
    {
      required: true,
      message: '活动名称不能为空',
      trigger: 'blur'
    }
  ],
  ownerId: [
    {
      required: true,
      message: '负责人不能为空',
      trigger: 'blur'
    }
  ]
})
// 控制对话框弹出
const dialogFormVisible = ref(false);
// 接收reload函数 新增用户成功后刷新页面
const reload = inject<Function>('reload');

// ==================== 3. 业务逻辑 ====================

// 日期时间选择器-禁用时间
const disabledDate = (time: Date) => {
  return time.getTime() < Date.now()
}
const onSearch = async (ruleFormRef: FormInstance | undefined) => {
  if (!ruleFormRef) return
  await ruleFormRef.validate(async (valid: boolean, fields: any) => {
    if (valid) {
      await fetchData(1, activityForm.value)
    } else {
      console.log('提交失败!', fields)
    }
  })
}
/**
 * 活动列表分页查询
 * @param page 页码
 * @param pageSize 每页显示记录数
 * @param conditions 搜索栏条件
 */
const fetchData = async (page: number, conditions?: Partial<SearchActivity>) => {
  const resp = await getActivityList(page, pagination.value.pageSize, conditions)
  activityTableData.value = resp.data.records
  pagination.value = {
    page: resp.data.currentPage || page,
    pageSize: resp.data.pageSize || pagination.value.pageSize,
    total: resp.data.total || 0
  }
  // paginationStore.setPage(pagination.value.page)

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
  paginationStore.setPage(page)
  fetchData(page, activityForm.value)
}
/**
 * 重置表单
 * @description 顶部条件搜索只有cost进行表单验证
 * (只有cost加了prop选型，条件搜索不是每个字段都必须的，而在新增或者编辑时，所有字段是必须的)
 * 所以重置表单时，其他字段无法通过 resetFields重置，因此手动重置
 */
const resetForm = async (ruleFormRef: FormInstance | undefined) => {
  activityForm.value = {
    owner: '',
    name: '',
    cost: undefined,
    startTime: undefined,
    endTime: undefined,
    createTime: undefined,
    editTime: undefined,
  }
  if (!ruleFormRef) return
  // 清空表单校验提示
  ruleFormRef?.clearValidate()
  await fetchData(1)
}
/**
 * 打开新增活动对话框
 */
const handleAdd = () => {
  // nextTick函数确保回调函数会在DOM更新完成后执行，从而保证回调函数能够获取到最新的DOM状态
  activityDialogForm.value = {}
  activityForm.value = {
    owner: '',
    name: '',
    cost: undefined,
    startTime: undefined,
    endTime: undefined,
    createTime: undefined,
    editTime: undefined,
  }
  dialogFormVisible.value = true
}
/**
 * 打开编辑活动对话框
 */
const handleEdit = async (id: number) => {
  const resp = await getActivityById(id);
  activityDialogForm.value = resp.data
  dialogFormVisible.value = true
}

// 搜集活动Id 用于批量删除
const activityIds = ref<number[]>([])
/**
 * 活动表格多选
 * @param selection
 */
const handleSelectionChange = (selection: any[]) => {
  activityIds.value = []
  selection.forEach(data => {
    activityIds.value.push(data.id)
  })
}
/**
 * 单个删除活动
 * @param id
 */
const handleDel = async (id: number) => {
  paginationStore.setPage(pagination.value.page)

  const resp = await deleteActivity(id);
  if (resp.code == 200) {
    messageTip('删除成功', "success")
  } else {
    messageTip(resp.msg, "error")
  }
  // 回到之前删除所在的页码 用户体验良好
  handlePageChange(paginationStore.getPage())
}
/**
 * 活动批量删除
 */
const handleBatchDel = async () => {
  if (activityIds.value.length <= 0) {
    messageTip('请选择要删除的记录', "info")
    return
  }
  await messageConfirm('确定删除活动?相关备注也将一并删除！操作不可逆!').then(async () => {
    const resp = await deleteBatchActivity(activityIds.value);
    if (resp.code == 200) {
      messageAlert('已删除' + resp.data + '个市场活动', "系统提醒")
    } else {
      messageTip('批量删除失败', "error")
    }
  })
  // 回到之前删除所在的页码 用户体验良好 写死了后期改
  await fetchData(paginationStore.getPage())
}
/**
 * 新增或者编辑活动
 */
const submitActivityForm = async (ruleFormRef: FormInstance | undefined) => {
  if (!ruleFormRef) return
  await ruleFormRef.validate(async (valid: boolean, fields: any) => {
    // 表单校验通过则处理业务逻辑
    if (valid) {
      // 编辑活动 先根据Id查询详情 是根据活动Id查询的 如果有id就是编辑活动
      if (activityDialogForm.value.id ?? 0 > 0) {
        const resp = await editActivity(activityDialogForm.value);
        if (resp.code == 200) {
          messageTip('修改成功', "success")
          dialogFormVisible.value = false
        } else {
          messageTip(resp.msg, "error")
        }
        // 路由页面刷新
        reload?.()
        return
      }
      const resp = await addActivity(activityDialogForm.value)
      if (resp.code == 200) {
        messageTip('录入成功', "success")
      } else {
        messageTip(resp.msg, "error")
      }
      // 路由页面刷新
      reload?.()
      dialogFormVisible.value = false
    } else {
      console.log('提交失败!', fields)
    }
  })
}
/**
 * 活动详情
 * @param id
 */
const detail = (id: number) => {
  router.push('/dashboard/activity/' + id)
}

onMounted(async () => {
  await fetchData(1)
  await loadOwner()
})
</script>
<template>
  <!-- 顶部搜索栏 -->
  <div class="search-form-container">
    <el-form
        :inline="true"
        :model="activityForm"
        class="enhanced-form-inline"
        label-position="top"
        ref="ruleFormRef"
        :rules="rules"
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
              :value="item.name"
          />
        </el-select>
      </el-form-item>

      <el-form-item label="活动名称" class="form-item-enhanced">
        <el-input
            v-model="activityForm.name"
            placeholder="请输入活动名称"
            class="form-input-enhanced"
            clearable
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

      <el-form-item label="活动预算(元)" class="form-item-enhanced" prop="cost">
        <el-input
            v-model="activityForm.cost"
            placeholder="请输入活动预算"
            class="form-input-enhanced"
            clearable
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
            @click="onSearch(ruleFormRef)"
            class="action-button"
        >搜索
        </el-button>
        <el-button
            @click="resetForm(ruleFormRef)"
            class="action-button reset-button"
            plain
        >重置
        </el-button>
      </el-form-item>
    </el-form>
  </div>
  <!--新增 批量删除按钮-->
  <div class="action-buttons">
    <el-button type="primary" @click="handleAdd" size="large" class="action-btn">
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
  <!--活动列表表格-->
  <el-card class="table-card">
    <el-table
        :data="activityTableData"
        stripe
        highlight-current-row
        style="width: 100%"
        @selection-change="handleSelectionChange"
        size="small"
        class="custom-table"
        height="500px"
    >
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column type="index" label="序号" width="60" align="center"/>
      <el-table-column prop="owner" label="负责人" align="center"/>
      <el-table-column prop="name" label="活动名称" show-overflow-tooltip align="center"/>
      <el-table-column prop="startTime" label="开始时间" show-overflow-tooltip align="center"/>
      <el-table-column prop="endTime" label="结束时间" show-overflow-tooltip align="center"/>
      <el-table-column prop="cost" label="活动预算(元)" width="180px" align="center"/>
      <el-table-column prop="createTime" label="创建时间" show-overflow-tooltip align="center"/>
      <el-table-column prop="options" label="操作" width="240" align="center">
        <template #default="scope">
          <!--  (scope.row.id)指当前表格行数据对象中的id字段  前面已经使用了分页查询查后端的数据返回前端的表格上 因此 scope.row.id与后端的活动的Id对应上      -->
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
          v-model:page-size="pagination.pageSize"
          v-model:current-page="pagination.page"
          @prev-click="handlePageChange"
          @next-click="handlePageChange"
          @current-change="handlePageChange"/>
    </div>
  </el-card>

  <!-- 新增 编辑活动对话框 -->
  <el-dialog v-model="dialogFormVisible" :title="activityDialogForm.id ? '编辑活动' : '新增活动'" width="55%">
    <el-form :model="activityDialogForm"
             label-position="left"
             size="large"
             :rules="rules"
             ref="ruleFormRef">
      <el-form-item label="负责人" prop="ownerId">
        <el-select v-model="activityDialogForm.ownerId" placeholder="请选择负责人" clearable>
          <el-option
              v-for="item in ownerOptions"
              :key="item.id"
              :label="item.name"
              :value="item.id"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="活动名称" prop="name">
        <el-input v-model="activityDialogForm.name" placeholder="请输入活动名称"/>
      </el-form-item>
      <el-form-item label="开始时间" class="form-item-enhanced" prop="startTime">
        <el-date-picker
            v-model="activityDialogForm.startTime"
            type="date"
            placeholder="请选择开始时间"
            clearable
            value-format="YYYY-MM-DD HH:mm:ss"
            class="form-input-enhanced"
        />
      </el-form-item>
      <el-form-item label="结束时间" class="form-item-enhanced" prop="endTime">
        <el-date-picker
            v-model="activityDialogForm.endTime"
            type="date"
            placeholder="请选择结束时间"
            clearable
            value-format="YYYY-MM-DD HH:mm:ss"
            class="form-input-enhanced"
        />
      </el-form-item>
      <el-form-item label="活动预算" prop="cost" class="form-item-enhanced">
        <el-input v-model="activityDialogForm.cost" placeholder="请输入活动预算"/>
      </el-form-item>
      <el-form-item label="活动描述" class="form-item-enhanced">
        <el-input v-model="activityDialogForm.description" placeholder="填写活动信息" type="textarea"/>
      </el-form-item>
      <el-form-item>
        <div class="form-item-enhanced">
          <el-button @click="submitActivityForm(ruleFormRef)" type="primary">提交</el-button>
          <el-button type="info" @click="dialogFormVisible=false">
            取消
          </el-button>
        </div>
      </el-form-item>
    </el-form>
  </el-dialog>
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

.dialog-footer {
  display: flex;
  justify-content: center;
  gap: 20px;
  padding-top: 20px;
  border-top: 1px solid #eee;

  .el-button {
    padding: 10px 24px;
    border-radius: 6px;
    font-weight: 500;

    .el-icon {
      margin-right: 3px;
    }
  }
}
</style>
