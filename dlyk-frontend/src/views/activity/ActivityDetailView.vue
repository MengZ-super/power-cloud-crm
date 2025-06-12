<script setup lang="ts">

import router from "@/router";
import {getActivityById} from "@/api/actvity/activity.ts";
import type {Activity} from "@/type/activity/activityType.ts";
import type {ActivityRemark} from "@/type/activity/activityRemark.ts";
import type {FormInstance, FormRules} from "element-plus";
import {messageAlert, messageConfirm, messageTip} from "@/utils/message.ts";
import {
  addActivityRemark, deleteActivityRemark,
  editActivityRemark,
  getActivityRemarkById,
  getActivityRemarkList
} from "@/api/actvity/activityRemark.ts";
import type {Pagination} from "@/type/pageType.ts";
import {usePaginationStore} from "@/store/paginationStore.ts";

// 路由参数
const route = useRoute();
// const reload = inject<Function>("reload")
// 分页信息store
const paginationStore = usePaginationStore();
// 表单引用对象
const activityRemarkRef = ref<FormInstance>();
// 活动详情数据模型
const activityCardItems = ref<Activity>({
  id: 0,
  owner: '',
  ownerId: 0,
  name: '',
  cost: 0,
  startTime: new Date(),
  endTime: new Date(),
  createTime: new Date(),
  editTime: new Date(),
  description: '',
  createActivityUser: '',
  editActivityUser: '',
})
// 添加活动备注时所需的类型
type activityRemarkToAdd = Pick<ActivityRemark, "activityId" | "noteContent">
// 添加活动备注数据模型
const activityRemarkToAddForm = ref<activityRemarkToAdd>({
  activityId: 0,
  noteContent: '',
})
// “活动备注” 表格数据模型
const activityRemarkTableData = ref<ActivityRemark[]>([
  {
    id: 0,
    activityId: 0,
    noteContent: '',
    editTime: new Date(),
    editUser: '',
    createUser: ''
  }
])
// 分页参数模型
const pagination = ref<Pagination>({
  page: 1,
  pageSize: 10,
  total: 0,
})
// “活动备注” 表单校验规则
const rules = ref<FormRules>({
  noteContent: [
    {required: true, message: '请输入备注内容', trigger: 'blur'},
    {min: 3, max: 200, message: '长度在 3 到 200 个字符', trigger: 'blur'},
  ],
})
// 备注对话框显示控制
const dialogFormVisible = ref<boolean>(false)
const activityRemarkToEditForm = ref<Partial<ActivityRemark>>({
  id: 0,
  noteContent: '',
})
// 脏状态检查 用于监听备注是否被修改
const isDirty = ref<boolean>(false)
const initialContent = ref('')
// 监听备注是否被修改
watch(() => activityRemarkToEditForm.value.noteContent,
    (newValue) => {
      isDirty.value = newValue !== initialContent.value
    }
)
/**
 * 返回上一步
 */
const goBack = () => {
  router.push("/dashboard/activity")
}
/**
 * 添加备注
 * @param activityRemarkRef
 */
const saveActivityRemarks = (activityRemarkRef: FormInstance | undefined) => {
  if (!activityRemarkRef) return
  // 获取表单数据
  activityRemarkRef.validate(async (valid: boolean) => {
    if (valid) {
      // 提交表单
      activityRemarkToAddForm.value.activityId = Number(route.params.id)
      const resp = await addActivityRemark(activityRemarkToAddForm.value)
      if (resp.code === 200) {
        messageTip('备注成功', "success")
        activityRemarkRef.resetFields()

        // 获取最新页码=最新总数/每页显示的条数（注意要向上取整）
        pagination.value.total++
        const newPage = Math.ceil(pagination.value.total / pagination.value.pageSize)

        // 刷新数据
        await fetchActivityRemarkLists(newPage, pagination.value.pageSize, Number(route.params.id))
      } else {
        messageTip('备注失败，系统异常', "error")
      }
      return
    } else {
      console.log('error submit!!')
    }
  })
}
/**
 * 查询活动详情
 */
const fetchActivityDetails = async () => {
  const id = Number(route.params.id);
  const resp = await getActivityById(id);
  activityCardItems.value = resp.data
}
/**
 * 活动备注列表分页查询
 * @param page
 * @param pageSize
 * @param activityId 当前所查看的活动的Id
 */
const fetchActivityRemarkLists = async (page: number, pageSize: number, activityId: number) => {
  const resp = await getActivityRemarkList(page, pageSize, activityId)
  activityRemarkTableData.value = resp.data.records
  pagination.value = {
    page: resp.data.currentPage,
    pageSize: resp.data.pageSize,
    total: resp.data.total,
  }
}
/**
 * 处理分页
 * @param page
 */
const handlePageChange = (page: number) => {
  fetchActivityRemarkLists(page, pagination.value.pageSize, Number(route.params.id))
}
/**
 * 编辑活动备注弹出对话框
 */
const handelEdit = async (id: number) => {
  dialogFormVisible.value = true
  activityRemarkRef.value?.clearValidate()
  // 回显活动备注信息
  const resp = await getActivityRemarkById(id);
  activityRemarkToEditForm.value = resp.data
  // 保存当前页到store
  paginationStore.setPage(pagination.value.page)
  // 备份 “活动备注”
  initialContent.value = resp.data.noteContent
}
/**
 * 单个删除
 */
const handelDel = async (id: number) => {
  paginationStore.setPage(pagination.value.page)
  await messageConfirm('确定删除该备注吗？')
      .then(async () => {
        const resp = await deleteActivityRemark(id);
        if (resp.code == 200) {
          messageTip('删除成功', "success")
        } else {
          messageTip('删除失败,异常', "error")
        }
        console.log('页码', pagination.value.page)
      })
      .catch(() => {
        messageTip('取消删除', "info")
      })
  // 回到之前删除备注所在的页码 用户体验良好
  handlePageChange(paginationStore.getPage())
}
/**
 * 根据活动备注Id 更新活动备注
 * @param activityRemarkRef
 */
const editRemarkSubmit = async (activityRemarkRef: FormInstance | undefined) => {
  if (!activityRemarkRef) return
  if (!isDirty.value) {
    messageAlert('内容未作任何修改', "温馨提示")
    return
  }
  await activityRemarkRef.validate(async (valid) => {
    if (valid) {
      const resp = await editActivityRemark(activityRemarkToEditForm.value);
      if (resp.code == 200) {
        messageTip('修改成功', "success")
      } else {
        messageTip('修改失败,异常', "error")
      }
      dialogFormVisible.value = false
      // reload?.()
      handlePageChange(paginationStore.getPage())
      return
    } else {
      console.log('error submit!!')
    }
  })
}
onMounted(async () => {
  await fetchActivityDetails()
  await fetchActivityRemarkLists(pagination.value.page, pagination.value.pageSize, Number(route.params.id))
})
</script>
<template>
  <div class="activity-detail-container">
    <!-- 主详情卡片 -->
    <el-card shadow="hover" class="detail-card">
      <el-descriptions title="活动详情" :column="2" border size="large">
        <!-- 基本信息 -->

        <el-descriptions-item label="活动名称" width="20%">
          <span class="detail-content">{{ activityCardItems.name }}</span>
        </el-descriptions-item>

        <el-descriptions-item label="活动编号" label-class-name="highlight-label">
          <span class="detail-content">{{ activityCardItems.id }}</span>
        </el-descriptions-item>


        <el-descriptions-item label="创建人">
          <el-tag size="large" type="info">{{ activityCardItems.createActivityUser || '暂无' }}</el-tag>
        </el-descriptions-item>

        <el-descriptions-item label="最近编辑人">
          <el-tag size="large" type="info">{{ activityCardItems.editActivityUser || '暂无' }}</el-tag>
        </el-descriptions-item>
        <!-- 时间信息 -->
        <el-descriptions-item label="开始时间">
          <el-tag type="info" size="large">
            {{ activityCardItems.startTime || '暂无' }}
          </el-tag>
        </el-descriptions-item>

        <el-descriptions-item label="结束时间">
          <el-tag type="info" size="large">
            {{ activityCardItems.endTime || '暂无' }}
          </el-tag>
        </el-descriptions-item>

        <el-descriptions-item label="创建时间">
          <el-tag type="info" size="large">
            {{ activityCardItems.createTime || '暂无' }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="修改时间">
          <el-tag type="info" size="large">
            {{ activityCardItems.editTime || '暂无' }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="活动负责人" :span="2">
          <el-tag size="large" type="primary">{{ activityCardItems.owner }}</el-tag>
        </el-descriptions-item>
        <!-- 活动描述（独占一行） -->
        <el-descriptions-item
            label="活动描述"
            :span="2"
        >
          <div class="description-text">
            {{ activityCardItems.description || '暂无描述' }}
          </div>
        </el-descriptions-item>
      </el-descriptions>
    </el-card>

    <!-- 备注编辑区域 -->
    <el-card shadow="hover" class="note-card">
      <el-descriptions title="活动备注" :column="1" border>
        <el-descriptions-item>
          <el-form :model="activityRemarkToAddForm" ref="activityRemarkRef" :rules="rules">
            <el-form-item prop="noteContent">
              <el-input type="textarea" :rows="6" v-model="activityRemarkToAddForm.noteContent" placeholder="填写备注"/>
            </el-form-item>
          </el-form>
          <div class="button-group">
            <el-button type="primary" @click="saveActivityRemarks(activityRemarkRef)">提交</el-button>
            <el-button @click="goBack" plain type="primary">返回</el-button>
          </div>
        </el-descriptions-item>
      </el-descriptions>

    </el-card>

    <!-- 分割线-->
    <el-divider border-style="solid"/>

    <!--  备注表格区域  -->
    <el-table
        :data="activityRemarkTableData"
        size="large"
        height="250px"
        style="width: 100%">
      <el-table-column type="index" label="序号" width="60"/>
      <el-table-column prop="noteContent" label="备注内容" show-overflow-tooltip/>
      <el-table-column prop="createTime" label="备注时间"/>
      <el-table-column prop="createUser" label="备注人"/>
      <el-table-column prop="editTime" label="编辑时间"/>
      <el-table-column prop="editUser" label="编辑人"/>
      <el-table-column label="操作" fixed="right">
        <template #default="scope">
          <el-button @click="handelEdit(scope.row.id)" type="success">编辑</el-button>
          <el-button @click="handelDel(scope.row.id)" type="danger">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!--活动备注列表分页-->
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
  </div>
  <!--  编辑备注对话框-->
  <el-dialog v-model="dialogFormVisible" title="编辑活动备注" width="60%" draggable center>
    <el-form :model="activityRemarkToEditForm" ref="activityRemarkRef" size="large" :rules="rules">
      <el-form-item label="活动备注" prop="noteContent">
        <el-input
            :rows="8"
            v-model="activityRemarkToEditForm.noteContent"
            type="textarea"/>
      </el-form-item>
    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="editRemarkSubmit(activityRemarkRef)" type="primary">修改</el-button>
        <el-button type="info" @click="dialogFormVisible = false" plain>
          取消
        </el-button>
      </div>
    </template>
  </el-dialog>
</template>

<style scoped lang="scss">

.description-text {
  grid-column: 1 / -1; /* 网格布局跨列 */
  width: 100%;
  padding: 16px;
  background: var(--el-fill-color-light);
  border-radius: 8px;
}

.activity-detail-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;

  /* 卡片全局样式 */
  .detail-card, .note-card {
    margin-bottom: 24px;
    border-radius: 12px;
    border: none;
    box-shadow: var(--el-box-shadow-light);
    transition: box-shadow 0.3s;

    &:hover {
      box-shadow: var(--el-box-shadow);
    }

    :deep(.el-card__header) {
      border-bottom: 1px solid var(--el-border-color-lighter);
      padding: 16px 20px;
      background: var(--el-fill-color-lighter);
    }
  }

  /* 描述列表增强 */
  :deep(.el-descriptions) {
    --el-descriptions-item-bordered-label-bg: var(--el-fill-color-lighter);

    .el-descriptions__title {
      font-size: 18px;
      font-weight: 600;
      color: var(--el-text-color-primary);
      margin-bottom: 0;
    }

    .el-descriptions__body {
      background: transparent;
    }
  }

  /* 标签统一风格 */
  .el-tag {
    font-weight: 500;
    letter-spacing: 0.5px;
    border: none !important;

    &.el-tag--primary {
      background: var(--el-color-primary-light-9);
      color: var(--el-color-primary);
    }

    &.el-tag--success {
      background: var(--el-color-success-light-9);
      color: var(--el-color-success);
    }
  }

  /* 内容区域优化 */
  .detail-content {
    font-size: 15px;
    color: var(--el-text-color-regular);
  }

  /* 描述文本区块 */
  .description-text {
    padding: 16px;
    line-height: 1.8;
    background: var(--el-fill-color-light);
    border-radius: 8px;
    white-space: pre-wrap;
    word-break: break-word;
    font-size: 14px;
    color: var(--el-text-color-secondary);
  }

  /* 备注区域特殊处理 */
  .note-card {
    :deep(.el-descriptions__body) {
      padding: 0;
    }

    .el-textarea {
      margin-bottom: 16px;
    }

    .el-button {
      margin-right: 12px;
      padding: 10px 20px;
      border-radius: 6px;
      font-weight: 500;

      &--success {
        background: var(--el-color-success-light-9);
        border-color: var(--el-color-success-light-7);
      }
    }
  }

  /* 按钮组布局 */
  .button-group {
    display: flex;
    justify-content: flex-end;
    gap: 12px;
    margin-top: 16px;
  }

  /* 表格优化 */
  .el-table {
    margin-top: 24px;
    border-radius: 12px;
    overflow: hidden;

    :deep(th.el-table__cell) {
      background: var(--el-fill-color-lighter) !important;
      font-weight: 600;
    }

    .el-button {
      padding: 6px 12px;
      border-radius: 4px;
      font-size: 13px;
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
  }
}
</style>