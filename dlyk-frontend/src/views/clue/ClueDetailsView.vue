<script setup lang="ts">
import type {FormInstance, FormRules} from "element-plus";
import type {ClueRemark} from "@/type/clue/clueRemarkType.ts";
import type {Pagination} from "@/type/pageType.ts";
import {getClueById, getDicValueByTypeCode, getProductOps, transToCustomer} from "@/api/clue/clue.ts";
import {messageTip} from "@/utils/message.ts";
import type {ClueDetails} from "@/type/clue/clueDetailsType.ts";
import {addClueRemark, getClueRemarkList} from "@/api/clue/clueRemark.ts";
import type {ClueToCustomer} from "@/type/clue/clueToCustomerType.ts";

// ==================== 1. 类型定义 ====================
// 分页参数模型
const pagination = reactive<Pagination>({
  page: 1,
  pageSize: 10,
  total: 0,
})
// 路由页面刷新函数
const reload = inject<Function>('reload');
// 路由参数对象
const route = useRoute();
// 路由器对象
const router = useRouter();

// ==================== 2. 状态管理 ====================
// 线索跟踪表单引用
const clueId = ref(Number(route.params.id))
const clueRemarkFormRef = ref<FormInstance>();
// 线索转换表单引用对象
const convertCustomerFormRef = ref<FormInstance>();
// 线索详情表单数据
const clueDetail = ref<Partial<ClueDetails>>({})
// 线索跟踪表单数据
const clueRemarkForm = reactive<Partial<ClueRemark>>({})
// 线索跟踪表单验证
const clueRemarkFormRules = ref<FormRules>({
  noteWay: [
    {required: true, message: '请选择跟踪方式', trigger: 'blur'}
  ],
  noteContent: [
    {required: false, message: '跟踪内容不能为空', trigger: 'blur'},
    {min: 5, max: 255, message: '跟踪内容长度为5-255个字符', trigger: 'blur'}
  ]
})
// 线索历史跟踪记录表格
const clueRemarkList = ref<Partial<ClueRemark>[]>([])
// 跟踪方式下拉选择器
const noteWayOptions = ref([{id: 0, typeValue: ''}])
// 意向产品下拉选择器
const productOptions = ref([{id: 0, name: ''}])
// 线索转换为客户的对话框
const convertCustomerDialogVisible = ref<boolean>(false);
//定义线索转换为客户的验证规则
const convertCustomerRules = ref<FormRules>({
  product: [
    {required: true, message: '请选择意向产品', trigger: ['blur', 'change']}
  ],
  description: [
    {required: true, message: '客户描述不能为空', trigger: 'blur'},
    {min: 5, max: 255, message: '客户描述长度为5-255个字符', trigger: 'blur'}
  ],
  nextContactTime: [
    {required: true, message: '请选择下次联系时间', trigger: 'blur'}
  ]
})
// 定义线索转换为客户的表单
const customerTraceForm = ref<ClueToCustomer>({})

// ==================== 3. 业务逻辑 ====================
/**
 * 加载线索详情
 */
const loadClueDetails = async () => {
  const resp = await getClueById(Number(route.params.id));
  if (resp.code === 200) {
    clueDetail.value = resp.data
    return
  }
  messageTip(resp.msg, 'error')
}
/**
 * 加载字典值（线索跟踪方式）
 * @param typeCode
 */
const loadDicValue = async (typeCode: string) => {
  const resp = await getDicValueByTypeCode(typeCode);
  if (resp.code === 200) {
    noteWayOptions.value = resp.data
    return
  }
  messageTip(resp.msg, 'error')
}
/**
 * 线索跟踪记录分页查询
 */
const fetchClueRemarkList = async (clueId: number, page: number, pageSize: number) => {
  const resp = await getClueRemarkList(clueId, page, pageSize);
  clueRemarkList.value = resp.data.records
  pagination.page = resp.data.currentPage
  pagination.pageSize = resp.data.pageSize
  pagination.total = resp.data.total
}
const handlePageChange = () => {
  fetchClueRemarkList(Number(route.params.id), pagination.page, pagination.pageSize)
}
/**
 * 路由返回
 */
const goBack = () => {
  router.back()
}
/**
 * 线索跟踪提交
 */
const clueRemarkSubmit = async (clueRemarkFormRef: FormInstance | undefined) => {
  if (!clueRemarkFormRef) return
  await clueRemarkFormRef.validate(async (valid: boolean) => {
    if (valid) {
      clueRemarkForm.clueId = clueDetail.value.id
      const resp = await addClueRemark(clueRemarkForm);
      if (resp.code === 200) {
        messageTip('成功提交', 'success')
        clueRemarkFormRef?.resetFields()
        reload?.()
        return
      }
      messageTip(resp.msg, 'error')
    }
    messageTip('请检查表单填写是否正确', 'error')
  })

}
/**
 * 转为客户按钮
 */
const convertCustomer = () => {
  convertCustomerDialogVisible.value = true;
}
/**
 * 加载意向产品列表
 */
const loadProduct = async () => {
  const resp = await getProductOps();
  if (resp.code == 200) {
    productOptions.value = resp.data
  }
}
/**
 * 线索转换为客户表单提交
 * @param convertCustomerRefForm
 */
const convertCustomerSubmit = async (convertCustomerRefForm: FormInstance | undefined) => {
  if (!convertCustomerRefForm) return
  await convertCustomerRefForm.validate(async (valid: boolean) => {
    if (valid) {
      customerTraceForm.value.clueId = clueId.value
      const resp = await transToCustomer(customerTraceForm.value);
      if (resp.code == 200) {
        messageTip('成功转换', 'success')
        convertCustomerDialogVisible.value = false
        reload?.()
        return
      }
      messageTip(resp.msg, 'error')
    } else {
      console.log('表单验证失败')
    }
  })
}
const edit = (id:number) => {
  console.log(id)
}
const del = (id:number) => {
  console.log(id)
}
onMounted(() => {
  loadClueDetails()
  loadDicValue('noteWay')
  fetchClueRemarkList(Number(route.params.id), pagination.page, pagination.pageSize)
  loadProduct()
})

</script>

<template>
  <div class="clue-container">
    <!-- 客户信息卡片 -->
    <el-card class="clue-card">
      <el-form
          :model="clueRemarkForm"
          label-width="120px"
          ref="clueRemarkFormRef"
          :rules="clueRemarkFormRules"
      >
        <div class="form-grid">
          <!-- 第一列 -->
          <div class="form-column">
            <el-form-item label="线索负责人" class="form-item">
              <div class="desc">{{ clueDetail.owner || '暂无' }}&nbsp;</div>
            </el-form-item>

            <el-form-item label="客户姓名" class="form-item">
              <div class="desc">{{ clueDetail.fullName || '暂无' }}&nbsp;</div>
            </el-form-item>

            <el-form-item label="手机" class="form-item">
              <div class="desc">{{ clueDetail.phone || '暂无' }}&nbsp;</div>
            </el-form-item>

            <el-form-item label="年龄" class="form-item">
              <div class="desc">{{ clueDetail.age || '暂无' }}&nbsp;</div>
            </el-form-item>

            <el-form-item label="贷款" class="form-item">
              <div class="desc">{{ clueDetail.needLoan || '暂无' }}&nbsp;</div>
            </el-form-item>

            <el-form-item label="线索状态" class="form-item">
              <div class="desc">{{ clueDetail.state || '暂无' }}&nbsp;</div>
            </el-form-item>
          </div>

          <!-- 第二列 -->
          <div class="form-column">
            <el-form-item label="所属活动" class="form-item">
              <div class="desc">{{ clueDetail.activity || '暂无' }}&nbsp;</div>
            </el-form-item>

            <el-form-item label="称呼" class="form-item">
              <div class="desc">{{ clueDetail.appellation || '暂无' }}&nbsp;</div>
            </el-form-item>

            <el-form-item label="微信" class="form-item">
              <div class="desc">{{ clueDetail.weixin || '暂无' }}&nbsp;</div>
            </el-form-item>

            <el-form-item label="职业" class="form-item">
              <div class="desc">{{ clueDetail.job || '暂无' }}&nbsp;</div>
            </el-form-item>

            <el-form-item label="意向状态" class="form-item">
              <div class="desc">{{ clueDetail.intentionState || '暂无' }}&nbsp;</div>
            </el-form-item>

            <el-form-item label="线索来源" class="form-item">
              <div class="desc">{{ clueDetail.source || '暂无' }}&nbsp;</div>
            </el-form-item>
          </div>

          <!-- 第三列 -->
          <div class="form-column">
            <el-form-item label="QQ" class="form-item">
              <div class="desc">{{ clueDetail.qq || '暂无' }}&nbsp;</div>
            </el-form-item>

            <el-form-item label="邮箱" class="form-item">
              <div class="desc">{{ clueDetail.email || '暂无' }}&nbsp;</div>
            </el-form-item>

            <el-form-item label="年收入" class="form-item">
              <div class="desc">{{ clueDetail.yearIncome || '暂无' }}&nbsp;</div>
              (万元)
            </el-form-item>

            <el-form-item label="住址" class="form-item">
              <div class="desc">{{ clueDetail.address || '暂无' }}&nbsp;</div>
            </el-form-item>

            <el-form-item label="意向产品" class="form-item">
              <div class="desc">{{ clueDetail.intentionProduct || '暂无' }}&nbsp;</div>
            </el-form-item>

            <el-form-item label="下次联系时间" class="form-item">
              <div class="desc">{{ clueDetail.nextContactTime || '暂无' }}&nbsp;</div>
            </el-form-item>
          </div>
        </div>

        <!-- 线索描述 -->
        <el-form-item label="线索描述" class="full-width">
          <div class="desc-textarea">{{ clueDetail.description }}&nbsp;</div>
        </el-form-item>

        <!-- 跟踪记录表单 -->
        <div class="tracking-section">
          <h3 class="section-title">填写跟踪记录</h3>

          <el-form-item label="跟踪内容" prop="noteContent" class="full-width">
            <el-input
                v-model="clueRemarkForm.noteContent"
                :rows="5"
                type="textarea"
                placeholder="请输入跟踪内容(可选)"
                resize="none"/>
          </el-form-item>

          <el-form-item label="跟踪方式" prop="noteWay" class="tracking-method">
            <el-select
                v-model="clueRemarkForm.noteWay"
                placeholder="请选择跟踪方式"
                style="width: 100%"
                clearable>
              <el-option
                  v-for="item in noteWayOptions"
                  :key="item.id"
                  :label="item.typeValue"
                  :value="item.id"/>
            </el-select>
          </el-form-item>

          <div class="form-actions">
            <el-button type="primary" @click="clueRemarkSubmit(clueRemarkFormRef)" class="action-btn">提交跟踪
            </el-button>
            <el-button type="success" @click="convertCustomer" class="action-btn">
              转换客户
            </el-button>
            <el-button @click="goBack" class="action-btn">返回</el-button>
          </div>
        </div>
      </el-form>
    </el-card>

    <!-- 跟踪记录表格 -->
    <el-card class="tracking-table-card">
      <h3 class="section-title">历史跟踪记录</h3>

      <el-table
          :data="clueRemarkList"
          style="width: 100%"
          stripe
          border>
        <el-table-column type="index" label="序号" width="60" align="center"/>
        <el-table-column prop="noteWay" label="跟踪方式" width="120" align="center"/>
        <el-table-column prop="noteContent" label="跟踪内容" min-width="200"/>
        <el-table-column prop="createTime" label="跟踪时间" width="160" align="center"/>
        <el-table-column prop="createBy" label="跟踪人" width="100" align="center"/>
        <el-table-column prop="editTime" label="编辑时间" width="160" align="center"/>
        <el-table-column prop="editBy" label="编辑人" width="100" align="center"/>
        <el-table-column label="操作" width="120" align="center">
          <template #default="scope">
            <el-button type="text" @click="edit(scope.row.id)" class="table-action">编辑</el-button>
            <el-divider direction="vertical"/>
            <el-button type="text" @click="del(scope.row.id)" class="table-action danger">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination-container">
        <el-pagination
            class="custom-pagination"
            background
            layout="prev, pager, next, jumper, total"
            :total="pagination.total"
            :page-size="pagination.pageSize"
            :current-page="pagination.page"
            @prev-click="handlePageChange"
            @next-click="handlePageChange"
            @current-change="handlePageChange"/>
      </div>
    </el-card>

    <!-- 线索转换为客户的弹窗（对话框） -->
    <el-dialog
        v-model="convertCustomerDialogVisible"
        title="线索转换客户"
        width="50%"
        center
        class="convert-dialog">
      <el-form
          ref="convertCustomerFormRef"
          :model="customerTraceForm"
          label-width="120px"
          :rules="convertCustomerRules">
        <el-form-item label="意向产品" prop="product">
          <el-select
              v-model="customerTraceForm.product"
              placeholder="请选择"
              style="width: 100%;">
            <el-option
                v-for="item in productOptions"
                :key="item.id"
                :label="item.name"
                :value="item.id"/>
          </el-select>
        </el-form-item>
        <el-form-item label="客户描述" prop="description">
          <el-input
              v-model="customerTraceForm.description"
              :rows="6"
              type="textarea"
              placeholder="请输入客户描述"/>
        </el-form-item>
        <el-form-item label="下次跟踪时间" prop="nextContactTime">
          <el-date-picker
              v-model="customerTraceForm.nextContactTime"
              type="datetime"
              style="width: 100%;"
              value-format="YYYY-MM-DD HH:mm:ss"
              placeholder="请选择下次跟踪时间"/>
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="convertCustomerDialogVisible = false">关 闭</el-button>
          <el-button type="primary" @click="convertCustomerSubmit(convertCustomerFormRef)">转 换</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<style scoped>
.clue-container {
  padding: 20px;
  background-color: #f5f7fa;
}

.clue-card, .tracking-table-card {
  margin-bottom: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.section-title {
  color: #409EFF;
  margin-bottom: 20px;
  padding-bottom: 10px;
  border-bottom: 1px solid #ebeef5;
}

.form-grid {
  display: flex;
  flex-wrap: wrap;
  gap: 15px;
}


.form-column {

  flex: 0 0 350px; /* 不伸缩，基础宽度350px */
}


.form-item {
  width: 100%;
  min-width: 300px;
  max-width: 350px;
}

.desc {
  background-color: #f8fafc;
  padding: 10px 15px;
  border-radius: 4px;
  border-left: 3px solid #409EFF;
  color: #606266;
}

.desc-textarea {
  background-color: #f8fafc;
  padding: 15px;
  border-radius: 4px;
  border-left: 3px solid #409EFF;
  color: #606266;
  min-height: 80px;
  line-height: 1.6;
}

.tracking-section {
  margin-top: 30px;
  padding-top: 20px;
  border-top: 1px dashed #dcdfe6;
}

.form-actions {
  display: flex;
  justify-content: flex-end;
  margin-top: 20px;
}

.action-btn {
  margin-left: 15px;
  min-width: 100px;
}

.tracking-table-card {
  margin-top: 30px;
}

.table-action {
  color: #409EFF;
  padding: 0 5px;
}

.table-action.danger {
  color: #F56C6C;
}

.pagination-container {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}

.convert-dialog .el-dialog__body {
  padding: 20px 30px;
}

.full-width {
  width: 100%;
}

.tracking-method {
  width: 300px;
  margin-top: 15px;
}

/* 响应式调整 */
@media (max-width: 1200px) {
  .form-column {
    min-width: 250px;
  }
}

@media (max-width: 768px) {
  .form-grid {
    flex-direction: column;
  }

  .form-column {
    min-width: 100%;
  }

  .tracking-method {
    width: 100%;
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
</style>