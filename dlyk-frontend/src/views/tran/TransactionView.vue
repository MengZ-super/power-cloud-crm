<script setup lang="ts">
import {deleteTranBatch, getTranDataListByPage} from "@/api/tran/tran.ts";
import type {ITran} from "@/type/tran/tranType.ts";
import {Delete, Edit, UploadFilled} from "@element-plus/icons-vue";
import type {FormInstance, FormRules, UploadInstance, UploadRequestOptions} from "element-plus";
import {deleteById, getTranById, importTranExcel, updateTran} from "@/api/tran/tran.ts";
import {messageConfirm, messageTip} from "@/utils/message.ts";
import type {Pagination} from "@/type/pageType.ts";
import {getDicValueByTypeCode} from "@/api/dic/dic.ts";
import {usePaginationStore} from "@/store/paginationStore.ts";

const paginationStore = usePaginationStore();
// 表格数据
const tableData = ref<ITran[]>([])
const pagination = ref<Pagination>({
  page: 1,
  pageSize: 10,
  total: 0,
})
// excel导入 对话框
const dialogImportVisible = ref(false)
// 更新交易对话框
const dialogEditVisible = ref(false)
// 文件上传引用对象
const uploadRef = ref<UploadInstance>()
const reload = inject<Function>('reload');
const ruleFormRef = ref<FormInstance>()
let ruleForm = ref<ITran>({
  expectedDate: new Date(),
  nextContactTime: new Date(),
})
// 表单验证规则
const rules = reactive<FormRules<ITran>>({
  money: [
    {required: true, message: '该项为必填项', trigger: 'blur'},
  ],
  expectedDate: [
    {required: true, message: '该项为必填项', trigger: 'blur'}
  ],
  stage: [
    {required: true, message: '该项为必填项', trigger: 'blur'}
  ],
  nextContactTime: [
    {required: true, message: '该项为必填项', trigger: 'blur'}
  ],
})
// 交易阶段下拉选择
const stageOptions = ref([
  {id: 0, typeValue: ''}
])
const tranSelectIds = ref<number[]>([])
/**
 * 加载表格
 */
const fetchDataList = async (page: number) => {
  const resp = await getTranDataListByPage(page, pagination.value.pageSize)
  if (resp.code == 200) {
    tableData.value = resp.data.records
    pagination.value.total = resp.data.total
    pagination.value.page = resp.data.page
  }
}

/**
 * 页码切换
 */
const toPage = (page: number) => {
  pagination.value.page = page
  paginationStore.setPage(page);
  fetchDataList(page)
}
/**
 * 导入按钮
 */
const excelImport = () => {
  dialogImportVisible.value = true
  uploadRef.value!.clearFiles();
}

/**
 * 上传excel到后端
 */
const uploadFile = async (param: UploadRequestOptions) => {
  const fileObj = param.file;
  const formData = new FormData();
  formData.append('file', fileObj)
  const resp = await importTranExcel(formData);
  if (resp.code === 200) {
    messageTip("导入成功", "success");
  } else {
    messageTip(resp.msg, "error");
  }
  uploadRef.value!.clearFiles();
}

/**
 * 开始上传按钮
 * 点击后触发 uploadFile
 */
const startUpload = () => {
  uploadRef.value!.submit();
  reload?.()
}

/**
 * 编辑按钮
 */
const handleEdit = async (id: number) => {
  ruleFormRef.value?.clearValidate()
  const res = await getTranById(id)
  ruleForm.value = res.data
  dialogEditVisible.value = true
}
/**
 * 单个删除
 */
const handleDel = async (id: number) => {
  const res = await deleteById(id)
  if (res.code == 200) {
    messageTip("已删除", "success")
    pagination.value.page = paginationStore.getPage()
    console.log('paged', pagination.value.page)
    await fetchDataList(pagination.value.page)
    return
  } else {
    messageTip('删除失败', "error");
  }
}
/**
 * 批量删除
 */
const deleteBatch = async () => {
  if (tranSelectIds.value.length == 0) {
    messageTip("请选择要删除的记录", "info")
    return
  }
  await messageConfirm('确定删除所选记录?').then(async () => {
    const res = await deleteTranBatch(tranSelectIds.value)
    if (res.code == 200) {
      messageTip("已删除", "success")
      pagination.value.page = paginationStore.getPage()
      await fetchDataList(pagination.value.page)
      return
    } else {
      messageTip('删除失败', "error");
    }
  }).catch(() => {
    messageTip('取消删除', "info")
  })

}
/**
 * 表格项选中
 */
const handleSelectChange = (selection: any[]) => {
  // 清除旧数据
  tranSelectIds.value = []
  selection.forEach(data => {
    tranSelectIds.value.push(data.id)
  })
}
/**
 * 获取交易阶段下拉选择 数据
 */
const fetchStageOption = async () => {
  const res = await getDicValueByTypeCode("stage")
  stageOptions.value = res.data
}
/**
 * 更新交易记录
 */
const update = async (formEl: FormInstance | undefined) => {
  if (!formEl) return
  await formEl.validate(async (valid, fields) => {
    if (valid) {
      console.log('submit!')
      const res = await updateTran(ruleForm.value)
      res.code == 200 ? messageTip("已更新", "success") : messageTip(res.msg, "error")
      dialogEditVisible.value = false
    } else {
      console.log('error submit!', fields)
      messageTip('请填写必填项', 'error')
    }
  })
}
onMounted(() => {
  fetchDataList(pagination.value.page)
  fetchStageOption()
})
</script>

<template>
  <div class="table-container">
    <div class="button-header">
      <el-button type="primary" plain size="large" @click="excelImport">
        <SvgIcon name="import" size="16" style="margin-right: 6px"/>
        导入
      </el-button>

      <el-button type="danger" plain size="large" @click="deleteBatch">
        <SvgIcon name="delete" size="16" style="margin-right: 6px"/>
        批量删除
      </el-button>
    </div>
    <el-table
        :data="tableData"
        style="width: 100%"
        stripe
        border
        fit
        size="default"
        highlight-current-row
        v-loading="tableData.length === 0"
        @selection-change="handleSelectChange"
        element-loading-text="数据加载中..."
        element-loading-background="rgba(255, 255, 255, 0.8)"
    >
      <el-table-column type="selection" width="55" align="center" fixed/>
      <el-table-column type="index" width="60" align="center" label="序号" fixed/>
      <el-table-column prop="tranNo" label="交易流水号" width="180" align="center"/>
      <el-table-column prop="customer" label="客户" width="120" align="center"/>
      <el-table-column prop="money" label="交易金额(元)" width="120" align="center">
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
                plain
                size="small"
                @click="handleEdit(scope.row.id)"
            >
              <el-icon>
                <Edit/>
              </el-icon>
              更新
            </el-button>
            <el-button
                type="danger"
                plain
                size="small"
                @click="handleDel(scope.row.id)"
            >
              <el-icon>
                <Delete/>
              </el-icon>
              删除
            </el-button>
          </el-button-group>
        </template>
      </el-table-column>
    </el-table>

    <div class="pagination-container">
      <el-pagination
          size="large"
          :current-page="pagination.page"
          :page-size="pagination.pageSize"
          :background="true"
          layout="total, prev, pager, next, jumper"
          :total="pagination.total"
          @current-change="toPage"
          @prev-click="toPage"
          @next-click="toPage"
      />
    </div>
  </div>

  <!--Excel导入交易记录-->
  <div class="dialog-import">
    <el-dialog v-model="dialogImportVisible" title="导入交易记录" width="800" draggable center>
      <el-upload
          class="upload-demo"
          drag
          ref="uploadRef"
          multiple
          accept=".xls,.xlsx"
          :auto-upload="false"
          :http-request="uploadFile"
      >
        <el-icon class="el-icon--upload">
          <upload-filled/>
        </el-icon>
        <div class="el-upload__text">
          拖拽文件到此或 <em>点击上传</em>
        </div>
        <template #tip>
          <div class="el-upload__tip">
            .xls 文件，且不超过 2MB
          </div>
        </template>
      </el-upload>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogImportVisible = false" size="large" type="info">取消</el-button>
          <el-button type="primary" @click="startUpload" size="large">上传</el-button>
        </span>
      </template>
    </el-dialog>
  </div>

  <!--更新交易记录表单-->
  <div class="form-container">
    <el-dialog v-model="dialogEditVisible" title="交易记录更新" center>
      <el-form
          ref="ruleFormRef"
          style="max-width: 600px"
          :model="ruleForm"
          :rules="rules"
          size="large"
          label-width="auto"
          label-position="left"
      >
        <el-form-item label="交易流水号">
          <el-input disabled v-model="ruleForm.tranNo"/>
        </el-form-item>
        <el-form-item label="客户">
          <el-input disabled v-model="ruleForm.customer"/>
        </el-form-item>
        <el-form-item label="交易金额(元)" prop="money">
          <el-input v-model="ruleForm.money"/>
        </el-form-item>
        <el-form-item label="预计成交日期" prop="expectedDate">
          <el-date-picker
              type="datetime"
              format="YYYY/MM/DD hh:mm:ss"
              value-format="YYYY-MM-DD h:m:s "
              v-model="ruleForm.expectedDate"/>
        </el-form-item>
        <el-form-item label="交易所处阶段" prop="stage">
          <el-select placeholder="请选择交易阶段" v-model="ruleForm.stage">
            <el-option
                v-for="item in stageOptions"
                :key="item.id"
                :label="item.typeValue"
                :value="item.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="交易描述" prop="description">
          <el-input type="textarea" clearable v-model="ruleForm.description"/>
        </el-form-item>
        <el-form-item label="下次联系时间" prop="nextContactTime">
          <el-date-picker type="datetime"
                          format="YYYY/MM/DD hh:mm:ss"
                          value-format="YYYY-MM-DD h:m:s "
                          clearable
                          v-model="ruleForm.nextContactTime"/>
        </el-form-item>
        <el-form-item>
          <el-button @click="dialogEditVisible = false">取消</el-button>
          <el-button type="primary" plain @click="update(ruleFormRef)">
            更新
          </el-button>
        </el-form-item>
      </el-form>
    </el-dialog>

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

.button-header {
  margin-bottom: 10px;
}

.dialog-footer {
  display: flex;
  justify-content: center;
  gap: 12px;
}
</style>
