<script setup lang="ts">
import {Delete, Edit} from "@element-plus/icons-vue";
import {
  deleteById,
  getProductDataListByPage,
  saveProductData,
  selectProductById,
  updateProductData
} from "@/api/product/product.ts";
import type {IProduct} from "@/type/product/productType.ts";
import type {FormInstance, FormRules} from "element-plus";
import {messageTip, messageConfirm} from "@/utils/message.ts";
import {usePaginationStore} from "@/store/paginationStore.ts";

const paginationStore = usePaginationStore();
const tableData = ref<IProduct[]>([])
// 分页数据
const pagination = ref({
  page: 1,
  pageSize: 10,
  total: 0
})
const dialogVisible = ref(false)
const ruleFormRef = ref<FormInstance>();
const ruleForm = ref<Partial<IProduct>>({})
const rules = reactive<FormRules<IProduct>>({
  name: [
    {required: true, message: '该项为必填项', trigger: 'blur'},
    {min: 1, max: 10, message: '长度在 1 到 10 个字符', trigger: 'blur'},
  ],
  guidePriceS: [
    {required: true, message: '该项为必填项', trigger: 'blur'},
    {type: 'number', message: '请输入数字值', trigger: 'blur'}
  ],
  guidePriceE: [
    {required: true, message: '该项为必填项', trigger: 'blur'},
    {type: 'number', message: '请输入数字值', trigger: 'blur'}

  ],
  quotation: [
    {required: true, message: '该项为必填项', trigger: 'blur'},
    {type: 'number', message: '请输入数字值', trigger: 'blur'}

  ],
  state: [
    {required: true, message: '该项为必填项', trigger: 'blur'},
  ],
})
/**
 * 加载表格
 */
const fetchDataList = async (page: number) => {
  const resp = await getProductDataListByPage(page, pagination.value.pageSize)
  if (resp.code == 200) {
    tableData.value = resp.data.records
    pagination.value.total = resp.data.total
    pagination.value.page = resp.data.currentPage
    pagination.value.pageSize = resp.data.pageSize
  }
}
/**
 * 分页切换
 */
const handlePageChange = (page: number) => {
  pagination.value.page = page
  paginationStore.setPage(page);
  fetchDataList(page)
}
/**
 * 增加产品按钮
 */
const add = () => {
  ruleForm.value = {}
  ruleFormRef.value?.clearValidate()
  dialogVisible.value = true
}
/**
 * 修改按钮
 */
const handleEdit = async (id: number) => {
  ruleFormRef.value?.clearValidate()
  const res = await selectProductById(id)
  ruleForm.value = res.data
  dialogVisible.value = true
}
/**
 * 删除按钮
 */
const handleDel = async (id: number) => {
  const product = tableData.value.find(item => item.id == id);
  if (product?.state == 0) {
    messageTip('无法删除在售产品', 'warning')
    return
  }
  messageConfirm('确定要删除该产品?').then(async () => {
    const res = await deleteById(id)
    if (res.code == 200) {
      messageTip('删除成功', 'success')
      pagination.value.page = paginationStore.getPage()
      await fetchDataList(pagination.value.page)
      return
    }
    messageTip('删除出现错误，请询问管理员', 'error')
  }).catch((e) => {
    console.log(e)
  })
}
/**
 * 新增或修改请求
 */
const submitForm = async (formEl: FormInstance | undefined) => {
  if (!formEl) return
  await formEl.validate(async (valid, fields) => {
    if (valid) {
      // 新增
      if ((ruleForm.value.id ?? 0) <= 0) {
        const res = await saveProductData(ruleForm.value)
        if (res.code == 200) {
          messageTip('已添加', 'success')
        } else {
          messageTip('操作失败,请询问管理员', 'error')
        }
      } else {
        // 更新
        const res = await updateProductData(ruleForm.value)
        if (res.code == 200) {
          messageTip('已更新', 'success')
        } else {
          messageTip('操作失败，请询问管理员', 'error')
        }
      }
      // 获取最新页码=最新总数/每页显示的条数（注意要向上取整）
      pagination.value.total++
      const newPage = Math.ceil(pagination.value.total / pagination.value.pageSize)
      await fetchDataList(newPage)
      pagination.value.page = newPage
      dialogVisible.value = false
    } else {
      console.log('error submit!', fields)
    }
  })
}
onMounted(() => {
  fetchDataList(pagination.value.page)
})
</script>

<template>
  <div class="btn-header">
    <el-button type="primary" plain size="large" @click="add">
      <SvgIcon name="published" size="20"/>
      发布产品
    </el-button>
  </div>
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
                type="warning"
                size="small"
                plain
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
                plain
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

    <div class="pagination-container" v-if="pagination.total > 10">
      <el-pagination
          v-model:current-page="pagination.page"
          :background="true"
          size="large"
          layout="total, prev, pager, next, jumper"
          :total="pagination.total"
          @current-change="handlePageChange"
      />
    </div>
  </div>

  <div class="dialog-form">
    <el-dialog v-model="dialogVisible" :title="(ruleForm.id??0)>0?'更新产品信息':'发布产品'" width="500" center>
      <el-form
          ref="ruleFormRef"
          :model="ruleForm"
          :rules="rules"
          label-width="auto"
          label-position="left"
          size="large"
      >
        <el-form-item label="产品名称" prop="name">
          <el-input v-model="ruleForm.name" clearable/>
        </el-form-item>
        <el-form-item label="官方指导起始价(万元)" prop="guidePriceS">
          <el-input v-model.number="ruleForm.guidePriceS" clearable/>
        </el-form-item>
        <el-form-item label="官方指导最高价(万元)" prop="guidePriceE">
          <el-input v-model.number="ruleForm.guidePriceE" clearable/>
        </el-form-item>
        <el-form-item label="经销商报价(万元)" prop="quotation">
          <el-input v-model.number="ruleForm.quotation" clearable/>
        </el-form-item>
        <el-form-item label="状态" prop="state">
          <el-radio-group v-model="ruleForm.state">
            <el-radio :value="0" size="large" border>在售</el-radio>
            <el-radio :value="1" size="large" border>售罄</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <div class="dialog-btn">
        <el-button @click="dialogVisible = false" size="large">取消</el-button>
        <el-button type="primary" size="large" @click="submitForm(ruleFormRef)">保存</el-button>
      </div>
    </el-dialog>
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

.dialog-btn {
  display: flex;
  justify-content: flex-end;
}
</style>
