<script setup lang="ts">
import type {CustomerInfo} from "@/type/customer/CustomerInfo.ts";
import {getCustomerById} from "@/api/customer/customer.ts";
import type {CustomerRemarkAddOrUpdateDTO, ICustomerRemark} from "@/type/customer/customerRemark.ts";
import {
  addRemark, deleteRemarkBatch,
  deleteRemarkById,
  getCustomerRemarkById,
  getCustomerRemarkList,
  updateRemark
} from "@/api/customer/customerRemark.ts";
import {Back, Delete, Plus} from "@element-plus/icons-vue";
import type {FormInstance, FormRules} from "element-plus";
import {getDicValueByTypeCode} from "@/api/dic/dic.ts";
import {messageAlert, messageTip} from "@/utils/message.ts";
import {usePaginationStore} from "@/store/paginationStore.ts";

const paginationStore = usePaginationStore();
// 路由参数对象
const route = useRoute();
// 路由器对象
const router = useRouter();
// 客户Id
const customerId = Number(route.params.id);
const customerDetail = ref<Partial<CustomerInfo>>()
const tableData = ref<ICustomerRemark[]>([])
const pagination = ref({
  page: 1,
  pageSize: 10,
  total: 0
})
const dialogVisible = ref(false)
// 客户备注表单
const customerRemarkForm = ref<Partial<CustomerRemarkAddOrUpdateDTO>>({})
const ruleFormRef = ref<FormInstance>()
const rules = reactive<FormRules<CustomerRemarkAddOrUpdateDTO>>({
  noteWayId: [
    {
      required: true,
      message: '请填写跟踪内容',
      trigger: 'blur'
    }
  ],
  noteWay: [
    {
      required: true,
      message: '请填写跟踪内容',
      trigger: 'blur'
    }
  ],
  noteContent: [
    {
      required: true,
      message: '请填写跟踪内容',
      trigger: 'blur'
    }
  ]
})
// 跟踪方式下拉选择器
const options = ref([{
  id: 0,
  typeValue: ''
}])
// 表格多选
const customerRemarkIds = ref<number[]>([])
/**
 * 客户信息详情
 */
const fetchDetail = async () => {
  const res = await getCustomerById(customerId);
  customerDetail.value = res.data
}
/**
 * 返回按钮
 */
const goback = () => {
  router.push('/dashboard/customer')
}
/**
 * 客户备注分页查询
 */
const fetchTableData = async (page: number) => {
  const res = await getCustomerRemarkList(customerId, page, pagination.value.pageSize)
  tableData.value = res.data.records
  pagination.value.total = res.data.total
  pagination.value.page = res.data.page
  pagination.value.pageSize = res.data.pageSize

}
/**
 * 添加或者修改备注按钮
 */
const handleAdd = () => {
  ruleFormRef.value?.resetFields()
  customerRemarkForm.value = {}
  dialogVisible.value = true
}
/**
 * 获取下拉选择
 */
const fetchOptions = async () => {
  const res = await getDicValueByTypeCode('noteWay')
  options.value = res.data
}
/**
 * 分页切换
 */
const toPage = (page: number) => {
  // 分页切换更新表格前，存储之前的页码
  paginationStore.setPage(page)
  fetchTableData(page)
}
/**
 * 修改备注
 */
const handleEdit = async (id: number) => {
  dialogVisible.value = true
  const res = await getCustomerRemarkById(id);
  if (!res.data) {
    messageTip('备注不存在', 'error')
    dialogVisible.value = false
    return
  }
  customerRemarkForm.value = res.data
}
/**
 * 添加或修改备注表单提交
 */
const handleSubmit = async (formEl: FormInstance | undefined) => {
  if (!formEl) return
  await formEl.validate(async (valid, fields) => {
    if (valid) {
      customerRemarkForm.value.customerId = customerId;
      if (customerRemarkForm.value.id ?? 0 > 0) {
        //  修改
        const res = await updateRemark(customerRemarkForm.value);
        if (res.code == 200) {
          messageTip('备注已更新', 'success')
        } else {
          messageTip(res.message, 'error')
        }
      } else {
        //  新增
        const res = await addRemark(customerRemarkForm.value);
        if (res.code == 200) {
          messageTip('已备注', 'success')
        } else {
          messageTip(res.message, 'error')
        }
        // 获取最新页码=最新总数/每页显示的条数（注意要向上取整）
        pagination.value.total++
        const newPage = Math.ceil(pagination.value.total / pagination.value.pageSize)
        await fetchTableData(newPage)
        pagination.value.page = newPage
      }
      dialogVisible.value = false
    } else {
      console.log('error submit!', fields)
    }
  })
}
/**
 * 单个删除备注
 */
const handleDelete = async (id: number) => {
  const res = await deleteRemarkById(id);
  res.code == 200 ? messageTip('已删除', 'success') : messageTip(res.message, 'error')
  pagination.value.total++
  const newPage = Math.ceil(pagination.value.total / pagination.value.pageSize)
  await fetchTableData(newPage)
  pagination.value.page = newPage
}
/**
 * 批量删除备注
 */
const handleDeleteBatch = async () => {
  if (customerRemarkIds.value.length == 0) {
    messageAlert('请选择要删除的项', '批量删除')
    return
  }
  console.log('page', pagination.value.page)

  const res = await deleteRemarkBatch(customerRemarkIds.value);
  res.code == 200 ? messageTip('已删除', 'success') : messageTip(res.message, 'error')
  // 从Store获取之前的页码，如果从第2页删除，则删除后还在第2页，不会重新跳转到第1页，用户体验好
  pagination.value.page = paginationStore.getPage()
  await fetchTableData(pagination.value.page)

  // reload?.()
};
/**
 * 表格勾选选择项发生变化时会触发该事件
 */
const handleSelectionChange = (selection: any[]) => {
  customerRemarkIds.value = []
  selection.forEach(data => {
    customerRemarkIds.value.push(data.id)
  })
}
onMounted(() => {
  fetchDetail()
  fetchTableData(pagination.value.page)
  fetchOptions()
})
</script>
<template>
  <div class="customer-remark-container">
    <!-- 客户信息卡片 -->
    <el-card class="customer-info-card" shadow="hover">
      <el-button class="back-button" @click="goback">
        <el-icon size="20px">
          <Back/>
        </el-icon>
        返回
      </el-button>

      <el-descriptions
          class="customer-descriptions"
          :title="route.params.fullName + '的客户信息'"
          direction="vertical"
          :column="5"
          size="large"
          border
      >
        <el-descriptions-item label="相关线索">
          <el-link type="primary" underline target="_blank" :href="'/dashboard/clue/details/' + customerId">
            查看Ta的线索
          </el-link>
        </el-descriptions-item>
        <el-descriptions-item label="意向产品">{{ customerDetail?.product }}</el-descriptions-item>
        <el-descriptions-item label="客户描述信息" :span="2">{{ customerDetail?.description }}</el-descriptions-item>
        <el-descriptions-item label="记录创建人" :span="2">{{ customerDetail?.createBy }}</el-descriptions-item>
        <el-descriptions-item label="最近更新" :span="1">{{ customerDetail?.editBy || '暂无' }}</el-descriptions-item>
        <el-descriptions-item label="下次联系时间">
          <el-tag size="large" :type="customerDetail?.nextContactTime ? 'success' : 'info'">
            {{ customerDetail?.nextContactTime || '暂无' }}
          </el-tag>
        </el-descriptions-item>
      </el-descriptions>
    </el-card>

    <!-- 备注记录卡片 -->
    <el-card class="remark-list-card" shadow="hover">
      <div class="action-buttons">
        <el-button type="primary" plain @click="handleAdd">
          <el-icon>
            <Plus/>
          </el-icon>
          添加跟踪记录
        </el-button>
        <el-button type="danger" plain @click="handleDeleteBatch" :disabled="customerRemarkIds.length === 0">
          <el-icon>
            <Delete/>
          </el-icon>
          批量删除客户备注
        </el-button>
      </div>

      <el-table
          :data="tableData"
          stripe
          style="width: 100%"
          @selection-change="handleSelectionChange"
          class="remark-table"
      >
        <el-table-column type="selection" width="55"/>
        <el-table-column type="index" label="序号" width="80" align="center"/>
        <el-table-column prop="noteWay" label="跟踪方式" width="120"/>
        <el-table-column prop="noteContent" label="跟踪内容" min-width="180" show-overflow-tooltip/>
        <el-table-column prop="createBy" label="跟踪人" width="120"/>
        <el-table-column prop="editBy" label="编辑人" width="120"/>
        <el-table-column prop="createTime" label="创建时间" width="180"/>
        <el-table-column prop="editTime" label="修改时间" width="180"/>
        <el-table-column label="操作" width="180" fixed="right">
          <template #default="scope">
            <el-button
                type="primary"
                size="small"
                plain
                @click="handleEdit(scope.row.id)"
                icon="Edit"
            />
            <el-button
                type="danger"
                size="small"
                plain
                @click="handleDelete(scope.row.id)"
                icon="Delete"
            />
          </template>
        </el-table-column>
      </el-table>

      <el-pagination
          class="pagination"
          background
          size="large"
          layout="prev, pager, next, total"
          @prev-click="toPage"
          @next-click="toPage"
          @current-change="toPage"
          :current-page="pagination.page"
          :page-size="pagination.pageSize"
          :total="pagination.total"
      />
    </el-card>

    <!-- 新增/修改备注对话框 -->
    <el-dialog
        v-model="dialogVisible"
        :title="customerRemarkForm.id??0 > 0 ? '修改备注' : '添加备注'"
        width="500px"
        draggable
        class="remark-dialog"
    >
      <el-form :model="customerRemarkForm" ref="ruleFormRef" :rules="rules">
        <el-form-item label="跟踪方式" prop="noteWayId">
          <el-select
              v-model="customerRemarkForm.noteWayId"
              placeholder="请选择跟踪方式"
              clearable
              style="width: 100%"
          >
            <el-option
                v-for="item in options"
                :key="item.id"
                :label="item.typeValue"
                :value="item.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="跟踪内容" prop="noteContent">
          <el-input
              type="textarea"
              v-model="customerRemarkForm.noteContent"
              :rows="5"
              placeholder="请输入跟踪内容"
          />
        </el-form-item>
        <el-form-item class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="handleSubmit(ruleFormRef)">保存</el-button>
        </el-form-item>
      </el-form>
    </el-dialog>
  </div>
</template>

<style scoped lang="scss">
.customer-remark-container {
  padding: 20px;

  .customer-info-card {
    margin-bottom: 20px;

    .back-button {
      margin-bottom: 20px;
    }

    .customer-descriptions {
      margin-top: 10px;
    }
  }

  .remark-list-card {
    .action-buttons {
      margin-bottom: 20px;

      .el-button {
        margin-right: 10px;
      }
    }

    .remark-table {
      margin-bottom: 20px;

      :deep(.el-table__cell) {
        padding: 12px 0;
      }
    }

    .pagination {
      margin-top: 20px;
      justify-content: center;
    }
  }

  .remark-dialog {
    .dialog-footer {
      display: flex;
      justify-content: flex-end;
      margin-top: 20px;

      .el-button {
        margin-left: 10px;
      }
    }
  }
}
</style>
